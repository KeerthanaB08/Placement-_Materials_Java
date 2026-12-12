interface Camera {
    void takePhoto();
}
interface VideoRecorder {
    void recordVideo();
}
class MultipleInterfaceExample implements Camera, VideoRecorder {
    @Override
    public void takePhoto(){
        System.out.println("Taking a photo...");
    }
    @Override
    public void recordVideo() {
        System.out.println("Recording a video...");
    }
}
public class MultiInterface {
    public static void main(String[] args) {
        MultipleInterfaceExample obj = new MultipleInterfaceExample();
        obj.takePhoto();
        obj.recordVideo();
    }
    
}
