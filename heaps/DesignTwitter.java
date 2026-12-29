/******************************************************************************
 * DESIGN TWITTER
 *
 * LeetCode: 355
 * Problem: Design Twitter
 * Difficulty: Medium
 *
 * Design a simplified version of Twitter where users can post tweets, follow/unfollow
 * another user, and retrieve the 10 most recent tweets in the user's news feed.
 *
 * APPROACH:
 * * 1. Map each userId to a User object holding a followed set and the head of a linked list of Tweets.
 * * 2. Store tweets as linked-list nodes stamped with a global monotonically increasing timestamp so each user's
 * *    own tweets stay ordered newest-first without shifting arrays.
 * * 3. On getNewsFeed(userId), seed a max-heap ordered by timestamp with the TweetHead of each followed user
 * *    (including self), then repeatedly pop the newest tweet and push its `next` older tweet until 10 tweets
 * *    are collected or the heap is empty (k-way merge).
 *
 * Time: O(1) postTweet / follow / unfollow; O(k log k + m) getNewsFeed (k = followed users, m = up to 10 tweets fetched)
 * Space: O(U + T) where U = number of users and T = total tweets stored
 ******************************************************************************/

package heaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class DesignTwitter {

	private static int timeStamp = 0;
	Map<Integer, User> userMap;

	static class Tweet {
		int Id;
		int time;
		Tweet next;

		Tweet(int Id, int time) {
			this.time = time;
			this.Id = Id;
			this.next = null;
		}
	}

	static class User {
		int Id;
		HashSet<Integer> followed;
		Tweet TweetHead;

		User(int Id) {
			this.Id = Id;
			followed = new HashSet<>();
			// Follow self so a user's own tweets appear in their news feed
			follow(Id);
			TweetHead = null;
		}

		void follow(int Id) {
			followed.add(Id);
		}

		void unfollow(int Id) {
			// Guard against unfollowing self so own tweets remain visible unless re-followed
			if (Id != this.Id) {
				followed.remove(Id);
			}
		}

		void post(int tweetId) {
			// Prepend new tweet as head so per-user tweet list stays newest-first
			Tweet newTweet = new Tweet(tweetId, timeStamp++);
			newTweet.next = TweetHead;
			TweetHead = newTweet;
		}
	}

	public DesignTwitter() {
		userMap = new HashMap<>();
	}

	public void postTweet(int userId, int TweetId) {
		// Ensure user entry exists before posting
		userMap.putIfAbsent(userId, new User(userId));
		userMap.get(userId).post(TweetId);
	}

	public void follow(int followerId, int followeeId) {
		// Ensure both follower and followee exist; pass followeeId when creating the followee User
		userMap.putIfAbsent(followerId, new User(followerId));
		userMap.putIfAbsent(followeeId, new User(followeeId));
		userMap.get(followerId).follow(followeeId);
	}

	public void unfollow(int followerId, int followeeId) {
		// Ignore unfollow if follower has never been seen
		if (!userMap.containsKey(followerId)) {
			return;
		}
		userMap.get(followerId).unfollow(followeeId);
	}

	public List<Integer> getNewsFeed(int userId) {
		List<Integer> feed = new ArrayList<>();
		if (!userMap.containsKey(userId)) {
			return feed;
		}

		HashSet<Integer> followees = userMap.get(userId).followed;

		// Max-heap keeps the tweet with the largest (most recent) timestamp at the top
		PriorityQueue<Tweet> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.time, a.time));

		// Seed heap with each followed user's most recent tweet
		for (int uid : followees) {
			User u = userMap.get(uid);
			if (u != null && u.TweetHead != null) {
				maxHeap.offer(u.TweetHead);
			}
		}

		// Pop newest tweet and advance along that user's linked list until 10 items are gathered
		while (!maxHeap.isEmpty() && feed.size() < 10) {
			Tweet latest = maxHeap.poll();
			feed.add(latest.Id);
			if (latest.next != null) {
				maxHeap.offer(latest.next);
			}
		}

		return feed;
	}

	public static void main(String[] args) {

		// Initialize Twitter service and run sample feed/follow/unfollow operations
		DesignTwitter twitter = new DesignTwitter();

		// User 1 posts tweet 5, then checks feed -> [5]
		twitter.postTweet(1, 5);
		List<Integer> feedAfterFirstPost = twitter.getNewsFeed(1);

		// User 1 follows User 2; User 2 posts tweet 6 -> feed for User 1 is [6, 5]
		twitter.follow(1, 2);
		twitter.postTweet(2, 6);
		List<Integer> feedAfterFollowAndPost = twitter.getNewsFeed(1);

		// User 1 unfollows User 2 -> feed for User 1 reverts to [5]
		twitter.unfollow(1, 2);
		List<Integer> feedAfterUnfollow = twitter.getNewsFeed(1);

		// Print formatted summary table to console
		System.out.println("==========================================");
		System.out.println("              DESIGN TWITTER              ");
		System.out.println("==========================================");

		System.out.println("After User 1 Post (5)     : " + feedAfterFirstPost);
		System.out.println("After Follow 2 + Post (6) : " + feedAfterFollowAndPost);
		System.out.println("After Unfollow 2          : " + feedAfterUnfollow);

		System.out.println("==========================================");
		System.out.println("getNewsFeed: O(k log k + m) | Space: O(U + T)");
		System.out.println("==========================================");
	}
}