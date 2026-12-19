package util;

import java.util.Date;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

public class ToneGenerator {

    /**
     * Plays a sine wave tone.
     *
     * @param hz     Frequency in Hertz (e.g., 440 for Concert A)
     * @param msecs  Duration in milliseconds
     * @param volume Volume level from 0.0 (mute) to 1.0 (max)
     */
    public static void playTone(int hz, int msecs, double volume) throws LineUnavailableException {
        // Clamp volume between 0.0 and 1.0
        //volume = Math.max(0.0, Math.min(1.0, volume));
        volume = Math.clamp(volume, 0.0, 1.0);

        float sampleRate = 44100f; // Standard CD quality sample rate
        int numSamples = (int) ((msecs / 1000.0) * sampleRate);
        byte[] buffer = new byte[numSamples];

        // Generate the sine wave
        for (int i = 0; i < numSamples; i++) {
            double angle = 2.0 * Math.PI * i * hz / sampleRate;
            // Scale by 127 (max amplitude for 8-bit signed PCM) and volume
            buffer[i] = (byte) (Math.sin(angle) * 127.0 * volume);
        }

        // Define audio format: 44.1kHz, 8-bit, mono, signed, big-endian
        AudioFormat format = new AudioFormat(sampleRate, 8, 1, true, false);

        // Open the audio line and play the buffer
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();
            line.write(buffer, 0, buffer.length);
            line.drain(); // Wait until all audio data has finished playing
        }
    }

    static void main() {
        long timeDiff = 1000 * 60 * 60 * 4;
        long startTime = new Date().getTime();
        long loopTime = new Date().getTime();

        double volumePercent = 0.1;
        int msecs = 50;
        long sleepInMillSecs = 3000;

        while (loopTime - startTime < timeDiff) {
            System.out.print("startTime: " + startTime);
            System.out.println("loopTime: " + loopTime);

            try {
                playTone(440, msecs, volumePercent);
                Thread.sleep(sleepInMillSecs);

                playTone(660, msecs, volumePercent);
                //playTone(880, msecs, volumePercent);
                Thread.sleep(sleepInMillSecs);

            } catch (LineUnavailableException | InterruptedException e) {
                System.out.println(e.getMessage());
            }

            loopTime = new Date().getTime();
        }

    }
}