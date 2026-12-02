/**
 * LeetCode 355 - Design Twitter (Medium)
 * Day 20 - Design
 *
 * Problem: Design a simplified Twitter. postTweet(userId, tweetId)
 * posts a tweet (tweet IDs are unique); getNewsFeed(userId) returns
 * the 10 most recent tweet IDs from the user and everyone they
 * follow, newest first; follow / unfollow manage the follow graph.
 * Constraints: user IDs 1..500, at most 3 * 10^4 calls in total.
 * Example: postTweet(1, 5), getNewsFeed(1) -> [5], follow(1, 2),
 * postTweet(2, 6), getNewsFeed(1) -> [6, 5], unfollow(1, 2),
 * getNewsFeed(1) -> [5]
 *
 * Approach: Keep a global, ever-increasing timestamp so tweets from
 * different users can be compared, and store each user's tweets in
 * their own list of (time, tweetId) pairs plus a set of followees
 * per user. A feed is a k-way merge of recent tweets: each user's
 * list is already in time order, and only the last 10 tweets of any
 * one user can make the top 10, so collect at most those, keep the
 * 10 largest timestamps in a min-heap, and read them out newest
 * first. The user is always included in their own feed, so follow
 * and unfollow only touch the followee set (a user following
 * themselves is a no-op; unfollowing someone not followed is
 * harmless, since a set discard never throws).
 *
 * Time: postTweet O(1); follow/unfollow O(1); getNewsFeed
 * O(F log 10) where F is the number of followees, i.e. effectively
 * O(F) — the heap never grows past 10 entries
 * Space: O(total tweets + total follow edges)
 */
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

class Twitter {
    // userId -> list of [time, tweetId], oldest first
    private final Map<Integer, List<int[]>> tweets = new HashMap<>();
    // followerId -> set of followeeIds (never contains the user themself)
    private final Map<Integer, Set<Integer>> follows = new HashMap<>();
    private int time = 0;

    public Twitter() {
    }

    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>())
              .add(new int[] { ++time, tweetId });
    }

    public List<Integer> getNewsFeed(int userId) {
        // Min-heap by time, capped at 10: the smallest of the current
        // top 10 sits at the root and is replaced by anything newer.
        PriorityQueue<int[]> top = new PriorityQueue<>(
                Comparator.comparingInt(t -> t[0]));
        addRecent(top, userId);
        for (int followee : follows.getOrDefault(userId, Set.of())) {
            addRecent(top, followee);
        }
        List<Integer> feed = new ArrayList<>();
        while (!top.isEmpty()) {
            feed.add(top.poll()[1]);
        }
        // Heap gave oldest first; the feed must be newest first.
        java.util.Collections.reverse(feed);
        return feed;
    }

    private void addRecent(PriorityQueue<int[]> top, int userId) {
        List<int[]> list = tweets.getOrDefault(userId, List.of());
        // Only the user's 10 newest tweets can make anyone's top 10.
        for (int i = Math.max(0, list.size() - 10); i < list.size(); i++) {
            top.offer(list.get(i));
            if (top.size() > 10) {
                top.poll();
            }
        }
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return; // You always see your own tweets anyway.
        }
        follows.computeIfAbsent(followerId, k -> new HashSet<>())
               .add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        Set<Integer> followees = follows.get(followerId);
        if (followees != null) {
            followees.remove(followeeId);
        }
    }
}
