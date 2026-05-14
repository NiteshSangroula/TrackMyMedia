package com.nitesh.trackmymedia.implementations;

import com.nitesh.trackmymedia.entity.MediaType;
import com.nitesh.trackmymedia.media.MediaItem;
import com.nitesh.trackmymedia.trackable.BasicTrackable;

public class Movie extends MediaItem {

    public Movie(String title, int totalMinute, int currentMinute) {
        super(title, new BasicTrackable(totalMinute, currentMinute, MediaType.MOVIE));
    }

}
