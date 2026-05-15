package com.nitesh.trackmymedia.trackable;

import com.nitesh.trackmymedia.entity.MediaType;

import lombok.Setter;

@Setter
public class SeasonTrackable extends AbstractTrackable {
    private Integer season;

    public SeasonTrackable(Integer season, int totalEpisode, int currentEpisode, MediaType type) {
        super(totalEpisode, currentEpisode, type);
        this.season = season;
    }

    @Override
    public String getStatus() {
        if (season != null && season > 0) {
            return "Season " + season + " - Episode " + currentProgress + " of " + totalProgress;
        } else {
            return "Episode " + currentProgress + " of " + totalProgress;

        }
    }

    @Override
    public void updateProgress(int progress) {
        this.currentProgress = progress;
    }

    @Override
    public void nextChapter() {
        super.nextChapter();
    }

    @Override
    public void previousChapter() {
        super.previousChapter();
    }
}
