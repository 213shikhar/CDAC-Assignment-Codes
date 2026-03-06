#include<iostream>
using namespace std;

class Time{
    public:
    void set(int h, int m, int s);
    void inrement();
    void write() const;
    Time(int initH, int initM, int initS);
    Time();
    protected:
        int hrs;
        int mins;
        int secs;
};

enum  ZoneType {EST, CST, MST, PST, EDT, CDT, MDT, PDT };

// derive class
class  ExtTime  :  public  Time        
		// Time is the base class and use public inheritance
{
   public :
        void Set ( int h, int m, int s, ZoneType timeZone ) ;
        void Write ( )  const;    //overridden
        ExtTime (int initH, int initM, int initS, ZoneType initZone ):Time(initH, initM, initS) {
            zone = initZone;
        }   
        ExtTime (){
            zone = EST;
        }  // default constructor
    
    private :				
	    ZoneType  zone ; 	//  added data member

} ;
void ExtTime::set(int h, int m, int s, ZoneType timeZone){
    Time :: set (hours, minutes, seconds);  // same name function call
    zone  = timeZone ;
}
void  ExtTime :: Write ( )   const  // function overriding
{
   string  zoneString[8] = 
		{“EST”, “CST”, MST”, “PST”, “EDT”, “CDT”, “MDT”, “PDT”} ;

  Time :: Write ( ) ;
  cout  <<" "<<zoneString[zone]<<endl;
}
int main()
     {

	 	ExtTime    thisTime ( 8, 35, 0, PST ) ;
	 	ExtTime    thatTime ; 	        	      // default kconstructor called

		thatTime.Write( ) ;		      // outputs 00:00:00 EST
	
		thatTime.Set (16, 49, 23, CDT) ;   
		thatTime.Write( ) ;		      // outputs 16:49:23 CDT

		thisTime.Increment ( ) ;
		thisTime.Increment ( ) ;
		thisTime.Write ( ) ;		      // outputs 08:35:02  PST
	}