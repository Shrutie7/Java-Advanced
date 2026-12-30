package Collection.OOPS.Interface.devices;

public class SmartPhone implements Camera,MusicPlayer,Phone{
    @Override
    public void clickPhoto() {
        System.out.println("clicked....");
    }

    @Override
    public void cameraPowerOn() {
        System.out.println("Camera power on....");
    }

    @Override
    public void playMusic() {
        System.out.println("playing....");
    }

    @Override
    public void powerOn() {
        System.out.println("MusicPlayer power on");
    }

    @Override
    public void call() {
        System.out.println("calling...");
    }

    @Override
    public void phonePowerOn() {
        System.out.println("Phone power on....");
    }
}
