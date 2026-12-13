package Meet3;

public class homework4_3 {
    public static void main(String[] args) {
        double radius=6371.01;

        double atlantaLat=33.7490;
        double atlantaLon=-84.3880;
        double orlandoLat=28.5383;
        double orlandoLon=-81.3792;
        double savannahLat=32.0809;
        double savannahLon=-81.0912;
        double charlotteLat=35.2271;
        double charlotteLon=-80.8431;

        atlantaLat=Math.toRadians(atlantaLat);
        atlantaLon=Math.toRadians(atlantaLon);
        orlandoLat=Math.toRadians(orlandoLat);
        orlandoLon=Math.toRadians(orlandoLon);
        savannahLat=Math.toRadians(savannahLat);
        savannahLon=Math.toRadians(savannahLon);
        charlotteLat=Math.toRadians(charlotteLat);
        charlotteLon=Math.toRadians(charlotteLon);

        double distanceAtlantaCharlotte=radius*Math.acos(
            Math.sin(atlantaLat)*Math.sin(charlotteLat)+Math.cos(atlantaLat)*Math.cos(charlotteLat)*Math.cos(atlantaLon-charlotteLon)
        );

        double distanceCharlotteSavannah=radius*Math.acos(
            Math.sin(charlotteLat)*Math.sin(savannahLat)+Math.cos(charlotteLat)*Math.cos(savannahLat)*Math.cos(charlotteLon-savannahLon)
        );

        double distanceAtlantaSavannah=radius*Math.acos(
            Math.sin(atlantaLat)*Math.sin(savannahLat)+Math.cos(atlantaLat)*Math.cos(savannahLat)*Math.cos(atlantaLon-savannahLon)
        );

        double distanceSavannahOrlando=radius*Math.acos(
            Math.sin(savannahLat)*Math.sin(orlandoLat)+Math.cos(savannahLat)*Math.cos(orlandoLat)*Math.cos(savannahLon-orlandoLon)
        );

        double distanceOrlandoAtlanta=radius*Math.acos(
            Math.sin(orlandoLat)*Math.sin(atlantaLat)+Math.cos(orlandoLat)*Math.cos(atlantaLat)*Math.cos(orlandoLon-atlantaLon)
        );

        double a1=distanceAtlantaCharlotte;
        double b1=distanceCharlotteSavannah;
        double c1=distanceAtlantaSavannah;

        double s1=(a1+b1+c1)/2;
        double area1=Math.sqrt(
            s1*(s1-a1)*(s1-b1)*(s1-c1)
        );

        double a2=distanceAtlantaSavannah;
        double b2=distanceSavannahOrlando;
        double c2=distanceOrlandoAtlanta;

        double s2=(a2+b2+c2)/2;
        double area2= Math.sqrt(
            s2*(s2-a2)*(s2-b2)*(s2-c2)
        );
        double totalArea=area1+area2;

        System.out.println("The estimated area enclosed by the four cities is "+totalArea+" square kilometers.");
    }
}
