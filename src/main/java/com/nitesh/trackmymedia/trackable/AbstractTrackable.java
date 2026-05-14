package com.nitesh.trackmymedia.trackable;

import java.io.Serializable;

import com.nitesh.trackmymedia.entity.*;

//import lombok.AllArgsConstructor;
//import lombok.Builder;
import lombok.NoArgsConstructor;

//@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractTrackable implements Trackable, Serializable {
    protected int currentProgress;
    protected int totalProgress;
    protected MediaType type;

    public AbstractTrackable(int totalProgress, int currentProgress, MediaType type) {
        this.totalProgress = totalProgress;
        this.currentProgress = currentProgress;
        this.type = type;
    }
}
