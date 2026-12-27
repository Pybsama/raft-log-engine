package com.raftlog.raft;

/**
 * Raft {@code AppendEntries} RPC response with Raft §5.3 fast conflict-backtracking hints.
 *
 * @param term          responder's current term, for leader to update itself
 * @param success       {@code true} if follower contained entry matching {@code prevLogIndex}/{@code prevLogTerm}
 * @param matchIndex    highest log index known to match on the responder (or fallback hint on failure)
 * @param conflictTerm  on conflict, the term of the conflicting entry at {@code prevLogIndex} (or {@code 0} if absent)
 * @param conflictIndex on conflict, the first index of {@code conflictTerm} (or {@code lastLogIndex + 1} if log too short)
 */
public record AppendEntriesResponse(
        long term,
        boolean success,
        long matchIndex,
        long conflictTerm,
        long conflictIndex) {

    public AppendEntriesResponse(long term, boolean success, long matchIndex) {
        this(term, success, matchIndex, 0L, 0L);
    }

    public AppendEntriesResponse {
        if (term < 0) {
            throw new IllegalArgumentException("term must be >= 0, got: " + term);
        }
        if (matchIndex < 0) {
            throw new IllegalArgumentException("matchIndex must be >= 0, got: " + matchIndex);
        }
        if (conflictTerm < 0) {
            throw new IllegalArgumentException("conflictTerm must be >= 0, got: " + conflictTerm);
        }
        if (conflictIndex < 0) {
            throw new IllegalArgumentException("conflictIndex must be >= 0, got: " + conflictIndex);
        }
    }
}
