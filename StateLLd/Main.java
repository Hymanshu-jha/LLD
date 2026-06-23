package StateLLd;

class Music {
    String musicName;
    int duration;

    Music(String musicName, int duration) {
        this.musicName = musicName;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return musicName;
    }
}

abstract class State {

    abstract State play(MusicPlayer player, Music music);

    abstract State pause(MusicPlayer player);

    abstract State resume(MusicPlayer player);

    abstract State stop(MusicPlayer player);
}

class PlayingState extends State {

    State play(MusicPlayer player, Music music) {
        player.music = music;
        player.playedTime = 0;
        return player.playingState;
    }

    State pause(MusicPlayer player) {
        return player.pausedState;
    }

    State resume(MusicPlayer player) {
        return player.playingState;
    }

    State stop(MusicPlayer player) {
        player.music = null;
        player.playedTime = 0;
        return player.stoppedState;
    }
}

class PausedState extends State {

    State play(MusicPlayer player, Music music) {
        player.music = music;
        player.playedTime = 0;
        return player.playingState;
    }

    State pause(MusicPlayer player) {
        return player.pausedState;
    }

    State resume(MusicPlayer player) {
        return player.playingState;
    }

    State stop(MusicPlayer player) {
        player.music = null;
        player.playedTime = 0;
        return player.stoppedState;
    }
}

class StoppedState extends State {

    State play(MusicPlayer player, Music music) {
        player.music = music;
        player.playedTime = 0;
        return player.playingState;
    }

    State pause(MusicPlayer player) {
        return player.stoppedState;
    }

    State resume(MusicPlayer player) {
        return player.stoppedState;
    }

    State stop(MusicPlayer player) {
        return player.stoppedState;
    }
}

class MusicPlayer {

    Music music;
    int playedTime;

    private State state;

    final State playingState;
    final State pausedState;
    final State stoppedState;

    MusicPlayer() {
        this.playingState = new PlayingState();
        this.pausedState = new PausedState();
        this.stoppedState = new StoppedState();

        this.state = stoppedState;
    }

    public void play(Music music) {
        state = state.play(this, music);
    }

    public void pause() {
        state = state.pause(this);
    }

    public void resume() {
        state = state.resume(this);
    }

    public void stop() {
        state = state.stop(this);
    }

    public String getCurrentState() {
        return state.getClass().getSimpleName();
    }
}


public class Main {

    public static void main(String[] args) {

        MusicPlayer player = new MusicPlayer();

        Music song = new Music("Believer", 3);

        player.play(song);
        System.out.println(player.getCurrentState());

        player.pause();
        System.out.println(player.getCurrentState());

        player.resume();
        System.out.println(player.getCurrentState());

        player.stop();
        System.out.println(player.getCurrentState());
    }
}