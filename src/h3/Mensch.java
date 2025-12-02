package h3;

public class Mensch {
public String name;
public int gebJahr;
public int alter;

public void  setName(String a) {
name=a;	
}

public void setGebJahr(int a) {
	gebJahr=a;
}

public void setAlter() {
	alter=2025 - getGebJahr();
}

public String getName() {
	return name;
}

public int getGebJahr() {
	return gebJahr;
}
public int getAlter() {
	return alter;
}


}
