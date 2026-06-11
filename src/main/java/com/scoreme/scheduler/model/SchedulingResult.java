package com.scoreme.scheduler.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.Map;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"assignment", "penalty", "runtime_ms", "feasible", "violation_reason"})
public record SchedulingResult(
        @JsonProperty("assignment") Map<String, Integer> assignment,
        @JsonProperty("penalty") double penalty,
        @JsonProperty("runtime_ms") long runtimeMs,
        @JsonProperty("feasible") boolean feasible,
        @JsonProperty("violation_reason") String violationReason
) {
    
    public static SchedulingResult feasible(Map<String, Integer> assignment,
                                            double penalty,
                                            long runtimeMs) {
        return new SchedulingResult(assignment, penalty, runtimeMs, true, null);
    }

  
    public static SchedulingResult infeasible(long runtimeMs, String reason) {
        return new SchedulingResult(Map.of(), 0.0, runtimeMs, false, reason);
    }
}
