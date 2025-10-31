package m3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.l;
import d2.y;
import java.util.ArrayList;
import xd.n0;
import xd.t;

/* compiled from: TextInformationFrame.java */
/* loaded from: classes.dex */
public final class l extends h {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23100b;

    /* renamed from: c, reason: collision with root package name */
    public final t<String> f23101c;

    /* compiled from: TextInformationFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<l> {
        @Override // android.os.Parcelable.Creator
        public final l createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            readString.getClass();
            String readString2 = parcel.readString();
            String[] createStringArray = parcel.createStringArray();
            createStringArray.getClass();
            return new l(readString, readString2, t.r(createStringArray));
        }

        @Override // android.os.Parcelable.Creator
        public final l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l(String str, String str2, n0 n0Var) {
        super(str);
        ac.g.c(!n0Var.isEmpty());
        this.f23100b = str2;
        t<String> q10 = t.q(n0Var);
        this.f23101c = q10;
        q10.get(0);
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        if (y.a(this.f23089a, lVar.f23089a) && y.a(this.f23100b, lVar.f23100b) && this.f23101c.equals(lVar.f23101c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int d5 = a0.a.d(this.f23089a, 527, 31);
        String str = this.f23100b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return this.f23101c.hashCode() + ((d5 + i10) * 31);
    }

    @Override // m3.h
    public final String toString() {
        return this.f23089a + ": description=" + this.f23100b + ": values=" + this.f23101c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.media3.common.m.b
    public final void w(l.a aVar) {
        char c10;
        Integer num;
        String str = this.f23089a;
        str.getClass();
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c10 = '\r';
                    break;
                }
                c10 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c10 = 14;
                    break;
                }
                c10 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c10 = 15;
                    break;
                }
                c10 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c10 = 16;
                    break;
                }
                c10 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c10 = 17;
                    break;
                }
                c10 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c10 = 18;
                    break;
                }
                c10 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c10 = 19;
                    break;
                }
                c10 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c10 = 20;
                    break;
                }
                c10 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c10 = 21;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        t<String> tVar = this.f23101c;
        try {
            switch (c10) {
                case 0:
                case '\n':
                    aVar.f4152c = tVar.get(0);
                    return;
                case 1:
                case 11:
                    aVar.f4172y = tVar.get(0);
                    return;
                case 2:
                case '\f':
                    String str2 = tVar.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    aVar.f4167s = Integer.valueOf(parseInt);
                    aVar.f4168t = Integer.valueOf(parseInt2);
                    return;
                case 3:
                case 17:
                    aVar.f4151b = tVar.get(0);
                    return;
                case 4:
                case 18:
                    aVar.f4153d = tVar.get(0);
                    return;
                case 5:
                case 19:
                    aVar.f4173z = tVar.get(0);
                    return;
                case 6:
                case 20:
                    String str3 = tVar.get(0);
                    int i10 = y.f11361a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    if (split.length > 1) {
                        num = Integer.valueOf(Integer.parseInt(split[1]));
                    } else {
                        num = null;
                    }
                    aVar.f4161m = Integer.valueOf(parseInt3);
                    aVar.f4162n = num;
                    return;
                case 7:
                case 16:
                    aVar.f4150a = tVar.get(0);
                    return;
                case '\b':
                case 15:
                    aVar.f4171x = tVar.get(0);
                    return;
                case '\t':
                case 21:
                    aVar.f4166r = Integer.valueOf(Integer.parseInt(tVar.get(0)));
                    return;
                case '\r':
                    ArrayList a10 = a(tVar.get(0));
                    int size = a10.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                aVar.f4168t = (Integer) a10.get(2);
                            } else {
                                return;
                            }
                        }
                        aVar.f4167s = (Integer) a10.get(1);
                    }
                    aVar.f4166r = (Integer) a10.get(0);
                    return;
                case 14:
                    ArrayList a11 = a(tVar.get(0));
                    int size2 = a11.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                aVar.f4170w = (Integer) a11.get(2);
                            } else {
                                return;
                            }
                        }
                        aVar.f4169v = (Integer) a11.get(1);
                    }
                    aVar.u = (Integer) a11.get(0);
                    return;
                default:
                    return;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23089a);
        parcel.writeString(this.f23100b);
        parcel.writeStringArray((String[]) this.f23101c.toArray(new String[0]));
    }
}
