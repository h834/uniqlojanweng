package l2;

import com.facebook.stetho.server.http.HttpStatus;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: UtcTimingElement.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22140a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f22141b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f22142c;

    public o(String str, String str2) {
        this.f22140a = 0;
        this.f22141b = str;
        this.f22142c = str2;
    }

    public final void a(int[] iArr, String str) {
        ((List) this.f22141b).add(iArr);
        ((List) this.f22142c).add(str);
    }

    public final byte[] b(j3.a aVar) {
        Object obj = this.f22142c;
        Object obj2 = this.f22141b;
        ((ByteArrayOutputStream) obj2).reset();
        try {
            DataOutputStream dataOutputStream = (DataOutputStream) obj;
            dataOutputStream.writeBytes(aVar.f17771a);
            dataOutputStream.writeByte(0);
            String str = aVar.f17772b;
            if (str == null) {
                str = "";
            }
            DataOutputStream dataOutputStream2 = (DataOutputStream) obj;
            dataOutputStream2.writeBytes(str);
            dataOutputStream2.writeByte(0);
            ((DataOutputStream) obj).writeLong(aVar.f17773c);
            ((DataOutputStream) obj).writeLong(aVar.f17774d);
            ((DataOutputStream) obj).write(aVar.f17775e);
            ((DataOutputStream) obj).flush();
            return ((ByteArrayOutputStream) obj2).toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final synchronized void c() {
        if (!((List) this.f22141b).isEmpty()) {
            return;
        }
        a(new int[]{0, 19}, "US/CA");
        a(new int[]{30, 39}, "US");
        a(new int[]{60, 139}, "US/CA");
        a(new int[]{300, 379}, "FR");
        a(new int[]{380}, "BG");
        a(new int[]{383}, "SI");
        a(new int[]{385}, "HR");
        a(new int[]{387}, "BA");
        a(new int[]{400, 440}, "DE");
        a(new int[]{450, 459}, "JP");
        a(new int[]{460, 469}, "RU");
        a(new int[]{471}, "TW");
        a(new int[]{474}, "EE");
        a(new int[]{475}, "LV");
        a(new int[]{476}, "AZ");
        a(new int[]{477}, "LT");
        a(new int[]{478}, "UZ");
        a(new int[]{479}, "LK");
        a(new int[]{480}, "PH");
        a(new int[]{481}, "BY");
        a(new int[]{482}, "UA");
        a(new int[]{484}, "MD");
        a(new int[]{485}, "AM");
        a(new int[]{486}, "GE");
        a(new int[]{487}, "KZ");
        a(new int[]{489}, "HK");
        a(new int[]{490, 499}, "JP");
        a(new int[]{HttpStatus.HTTP_INTERNAL_SERVER_ERROR, 509}, "GB");
        a(new int[]{520}, "GR");
        a(new int[]{528}, "LB");
        a(new int[]{529}, "CY");
        a(new int[]{531}, "MK");
        a(new int[]{535}, "MT");
        a(new int[]{539}, "IE");
        a(new int[]{540, 549}, "BE/LU");
        a(new int[]{560}, "PT");
        a(new int[]{569}, "IS");
        a(new int[]{570, 579}, "DK");
        a(new int[]{590}, "PL");
        a(new int[]{594}, "RO");
        a(new int[]{599}, "HU");
        a(new int[]{600, 601}, "ZA");
        a(new int[]{603}, "GH");
        a(new int[]{608}, "BH");
        a(new int[]{609}, "MU");
        a(new int[]{611}, "MA");
        a(new int[]{613}, "DZ");
        a(new int[]{616}, "KE");
        a(new int[]{618}, "CI");
        a(new int[]{619}, "TN");
        a(new int[]{621}, "SY");
        a(new int[]{622}, "EG");
        a(new int[]{624}, "LY");
        a(new int[]{625}, "JO");
        a(new int[]{626}, "IR");
        a(new int[]{627}, "KW");
        a(new int[]{628}, "SA");
        a(new int[]{629}, "AE");
        a(new int[]{640, 649}, "FI");
        a(new int[]{690, 695}, "CN");
        a(new int[]{700, 709}, "NO");
        a(new int[]{729}, "IL");
        a(new int[]{730, 739}, "SE");
        a(new int[]{740}, "GT");
        a(new int[]{741}, "SV");
        a(new int[]{742}, "HN");
        a(new int[]{743}, "NI");
        a(new int[]{744}, "CR");
        a(new int[]{745}, "PA");
        a(new int[]{746}, "DO");
        a(new int[]{750}, "MX");
        a(new int[]{754, 755}, "CA");
        a(new int[]{759}, "VE");
        a(new int[]{760, 769}, "CH");
        a(new int[]{770}, "CO");
        a(new int[]{773}, "UY");
        a(new int[]{775}, "PE");
        a(new int[]{777}, "BO");
        a(new int[]{779}, "AR");
        a(new int[]{780}, "CL");
        a(new int[]{784}, "PY");
        a(new int[]{785}, "PE");
        a(new int[]{786}, "EC");
        a(new int[]{789, 790}, "BR");
        a(new int[]{800, 839}, "IT");
        a(new int[]{840, 849}, "ES");
        a(new int[]{850}, "CU");
        a(new int[]{858}, "SK");
        a(new int[]{859}, "CZ");
        a(new int[]{860}, "YU");
        a(new int[]{865}, "MN");
        a(new int[]{867}, "KP");
        a(new int[]{868, 869}, "TR");
        a(new int[]{870, 879}, "NL");
        a(new int[]{880}, "KR");
        a(new int[]{885}, "TH");
        a(new int[]{888}, "SG");
        a(new int[]{890}, "IN");
        a(new int[]{893}, "VN");
        a(new int[]{896}, "PK");
        a(new int[]{899}, "ID");
        a(new int[]{900, 919}, "AT");
        a(new int[]{930, 939}, "AU");
        a(new int[]{940, 949}, "AZ");
        a(new int[]{955}, "MY");
        a(new int[]{958}, "MO");
    }

    public final String toString() {
        switch (this.f22140a) {
            case 0:
                return ((String) this.f22141b) + ", " + ((String) this.f22142c);
            default:
                return super.toString();
        }
    }

    public o(int i10) {
        this.f22140a = i10;
        if (i10 == 2) {
            this.f22141b = new AtomicInteger();
            this.f22142c = new AtomicInteger();
        } else if (i10 != 3) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
            this.f22141b = byteArrayOutputStream;
            this.f22142c = new DataOutputStream(byteArrayOutputStream);
        } else {
            this.f22141b = new ArrayList();
            this.f22142c = new ArrayList();
        }
    }
}
