package com.indivaragroup.question_17;

import java.util.Arrays;

public class MeetingScheduler {
    public static void main(String[] args) {
        int[][] meetings = {{1, 3}, {2, 4}, {4, 5}};

        Arrays.sort(meetings, (a, b) -> Integer.compare(a[1], b[1]));

        int maxMeetings = 0;
        int lastEndTime = -1;


        for (int i = 0; i < meetings.length; i++) {
            int startTime = meetings[i][0];
            int endTime = meetings[i][1];

            if (startTime >= lastEndTime) {
                maxMeetings++;
                lastEndTime = endTime;
            }
        }
        System.out.println(maxMeetings);
    }
}