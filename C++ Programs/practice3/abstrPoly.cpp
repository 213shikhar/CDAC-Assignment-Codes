// Create an abstract class MediaFile with pure virtual function play(). Derive AudioFile and VideoFile and override play(). Demonstrate polymorphism.
#include <iostream>
using namespace std;
class MediaFile {
public:
    // pvf
    virtual void play() = 0;
    // Virtual destructor
    virtual ~MediaFile() {}
};
class AudioFile : public MediaFile {
public:
    void play(){
        cout << "Playing audio file" << endl;
    }
};
// Derived class for video
class VideoFile : public MediaFile {
public:
    void play(){
        cout << "Playing video file" << endl;
    }
};
int main(){
    // Polymorphism-> Base class pointer to derived objects
    MediaFile* file1 = new AudioFile();
    MediaFile* file2 = new VideoFile();

    file1->play();  // from audio class
    file2->play();  // from video class 

    delete file1;
    delete file2;

    return 0;
}
/*PS C:\Users\shikh\Desktop\CDAC\CDAC C++\practice3> ./abstrPoly.exe
Playing audio file
Playing video file*/