class Twitter {

    private Map<Integer, List<Integer>> following;
    private Deque<Integer> tweets;
    private Map<Integer, Integer> tweetUserMap;

    public Twitter() {
        this.following = new HashMap<>();
        this.tweets = new ArrayDeque<>();
        this.tweetUserMap = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.push(tweetId);
        tweetUserMap.put(tweetId, userId);
    }

    public List<Integer> getNewsFeed(int userId) {
        return tweets.stream()
                .filter(tweetId -> {
                    int tweeterId = tweetUserMap.get(tweetId);
                    return tweeterId == userId
                            || following.getOrDefault(userId, Collections.emptyList())
                                    .contains(tweeterId);
                })
                .limit(10)
                .toList();
    }

    public void follow(int followerId, int followeeId) {
        this.following.computeIfAbsent(followerId, a -> new ArrayList<>()).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        this.following.get(followerId).removeIf(id -> id == followeeId);
    }
}
