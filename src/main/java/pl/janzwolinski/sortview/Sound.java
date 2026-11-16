package pl.janzwolinski.sortview;

import javax.sound.midi.*; //music interface
public class Sound {
    private Synthesizer synth;
    private MidiChannel channel;
    private int prevKey = -1;

    public Sound(){

        try {
            synth = MidiSystem.getSynthesizer();
            synth.open(); //initializing software synthesizer

            channel = synth.getChannels()[0]; //getting channel 0
            channel.programChange(79);

            channel.controlChange(91, 0);
            channel.controlChange(93, 0);
        } catch (MidiUnavailableException e) {
            System.out.println(e.getCause());
        }
    }

    public void makeSound(int val, int maxVal) {
        if (channel == null) return;

        if (prevKey != -1) {
            channel.noteOff(prevKey);
        }


        // key and velocity have range <0 , 127>


        int keyRange = 35;
        int key = 70 + (int)( ((double)val / maxVal) * keyRange );


        int velocityRange = 37;
        //int velocity = 90 + (int)( ((double)val / maxVal) * velocityRange );
        int velocity = 200;


        channel.noteOn(key, velocity);

        prevKey = key;
    }

    public void mute(){
        if (channel != null) {
            channel.controlChange(120, 0);
            channel.allNotesOff();
            prevKey = -1;
        }
    }
    public void close(){
        if (synth != null && synth.isOpen()) {
            synth.close();
        }
    }
}
