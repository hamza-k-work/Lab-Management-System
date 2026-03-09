public class Date{

private int day;
private int month;
private int year;

public Date(int day, int month, int year){

this.day=day;
this.month=month;
this.year=year;


}
public Date(Date other)
{
this.day=other.day;
this.month=other.month;
this.year=other.year;
}

public void setDay(int day)
{ if (day>=1 && day<=30)
      this.day=day;
  else
      
      System.out.println("Error. Day cant be negative");
}
public void setMonth(int month)
{ if (month>=1 && month<=12)
      this.month=month;
  else
      
      System.out.println("Error. Month cant be negative");
}

public void setYear(int year)
{ if (year<0)
      System.out.println("Error. Year cant be negative");
  else
      this.year=year;
}

public int getDay()
{ return day;}

public int getMonth()
{ return month;}

public int getYear()
{ return year;}

public boolean equals(Date other) {
        return this.day == other.day &&
               this.month == other.month &&
               this.year == other.year;
}
public String toString()
{  return String.format("%02d-%02d-%4d", day, month,year);
}	 

}
