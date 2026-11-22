/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package co.aospa.glyph.Utils;

/**
 * Keeps a pattern on the clock.
 *
 * Patterns have 60 frames a second and are made to match a sound. Sleeping one frame after
 * every write adds the time the write took, so the lights end up behind the sound. This
 * shows every frame at the time it is due instead, and skips a frame that is already over.
 */
public final class FrameClock {

    private static final long FRAME_NANOS = 1_000_000_000L / 60;

    private final long mStart = System.nanoTime();
    private long mFrames;

    /**
     * Moves on to the next frame and waits until it is due.
     *
     * @return false when the time of that frame has already passed and it should be skipped
     */
    public boolean next() throws InterruptedException {
        final long late = System.nanoTime() - (mStart + mFrames * FRAME_NANOS);
        mFrames++;
        if (late < 0) {
            Thread.sleep(-late / 1_000_000L, (int) (-late % 1_000_000L));
            return true;
        }
        return late < FRAME_NANOS;
    }
}
