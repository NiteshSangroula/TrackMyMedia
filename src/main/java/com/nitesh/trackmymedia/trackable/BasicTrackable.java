package com.nitesh.trackmymedia.trackable;

import lombok.AllArgsConstructor;
import com.nitesh.trackmymedia.entity.*;

@AllArgsConstructor
public class BasicTrackable extends AbstractTrackable {

    public BasicTrackable(int totalProgress, int currentProgress, MediaType type) {
        super(totalProgress, currentProgress, type);
    }

    @Override
    public String getStatus() {
        if (type == MediaType.BOOK) {
            return "Page " + currentProgress + " of " + totalProgress;
        } else {
            String currentTime = Integer.toString(currentProgress / 60) + ":" + Integer.toString(currentProgress % 60);
            String totalTime = Integer.toString(totalProgress / 60) + ":" + Integer.toString(totalProgress % 60);
            return "Time " + currentTime + " of " + totalTime;
        }
    }

    @Override
    public void updateProgress(int progress) {
        if (progress <= totalProgress) {
            this.currentProgress = progress;
        }
    }
}
