package l3;

import a2.p;
import ac.g;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.l;
import androidx.media3.common.m;
import com.facebook.stetho.websocket.CloseCodes;
import d2.k;
import d2.y;
import java.util.List;
import java.util.Map;

/* compiled from: IcyHeaders.java */
/* loaded from: classes.dex */
public final class b implements m.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int f22146a;

    /* renamed from: b, reason: collision with root package name */
    public final String f22147b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22148c;

    /* renamed from: d, reason: collision with root package name */
    public final String f22149d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f22150e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22151f;

    /* compiled from: IcyHeaders.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public final b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final b[] newArray(int i10) {
            return new b[i10];
        }
    }

    public b(int i10, int i11, String str, String str2, String str3, boolean z10) {
        g.c(i11 == -1 || i11 > 0);
        this.f22146a = i10;
        this.f22147b = str;
        this.f22148c = str2;
        this.f22149d = str3;
        this.f22150e = z10;
        this.f22151f = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(Map<String, List<String>> map) {
        boolean z10;
        int i10;
        List<String> list;
        String str;
        List<String> list2;
        String str2;
        List<String> list3;
        String str3;
        List<String> list4;
        boolean z11;
        List<String> list5;
        int i11;
        List<String> list6 = map.get("icy-br");
        boolean z12 = true;
        int i12 = -1;
        if (list6 != null) {
            String str4 = list6.get(0);
            try {
                i11 = Integer.parseInt(str4) * CloseCodes.NORMAL_CLOSURE;
                if (i11 > 0) {
                    z10 = true;
                } else {
                    try {
                        k.f("IcyHeaders", "Invalid bitrate: " + str4);
                        z10 = false;
                        i11 = -1;
                    } catch (NumberFormatException unused) {
                        p.p("Invalid bitrate header: ", str4, "IcyHeaders");
                        z10 = false;
                        i10 = i11;
                        list = map.get("icy-genre");
                        if (list == null) {
                        }
                        list2 = map.get("icy-name");
                        if (list2 == null) {
                        }
                        list3 = map.get("icy-url");
                        if (list3 == null) {
                        }
                        list4 = map.get("icy-pub");
                        if (list4 == null) {
                        }
                        list5 = map.get("icy-metaint");
                        if (list5 != null) {
                        }
                        int i13 = i12;
                        if (!z10) {
                        }
                    }
                }
            } catch (NumberFormatException unused2) {
                i11 = -1;
            }
            i10 = i11;
        } else {
            z10 = false;
            i10 = -1;
        }
        list = map.get("icy-genre");
        if (list == null) {
            str = list.get(0);
            z10 = true;
        } else {
            str = null;
        }
        list2 = map.get("icy-name");
        if (list2 == null) {
            str2 = list2.get(0);
            z10 = true;
        } else {
            str2 = null;
        }
        list3 = map.get("icy-url");
        if (list3 == null) {
            str3 = list3.get(0);
            z10 = true;
        } else {
            str3 = null;
        }
        list4 = map.get("icy-pub");
        if (list4 == null) {
            z11 = list4.get(0).equals("1");
            z10 = true;
        } else {
            z11 = false;
        }
        list5 = map.get("icy-metaint");
        if (list5 != null) {
            String str5 = list5.get(0);
            try {
                int parseInt = Integer.parseInt(str5);
                if (parseInt > 0) {
                    i12 = parseInt;
                } else {
                    try {
                        k.f("IcyHeaders", "Invalid metadata interval: " + str5);
                        z12 = z10;
                    } catch (NumberFormatException unused3) {
                        i12 = parseInt;
                        p.p("Invalid metadata interval: ", str5, "IcyHeaders");
                        int i132 = i12;
                        if (!z10) {
                        }
                    }
                }
                z10 = z12;
            } catch (NumberFormatException unused4) {
            }
        }
        int i1322 = i12;
        if (!z10) {
            return null;
        }
        return new b(i10, i1322, str, str2, str3, z11);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f22146a == bVar.f22146a && y.a(this.f22147b, bVar.f22147b) && y.a(this.f22148c, bVar.f22148c) && y.a(this.f22149d, bVar.f22149d) && this.f22150e == bVar.f22150e && this.f22151f == bVar.f22151f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12 = (527 + this.f22146a) * 31;
        int i13 = 0;
        String str = this.f22147b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = (i12 + i10) * 31;
        String str2 = this.f22148c;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        String str3 = this.f22149d;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return ((((i15 + i13) * 31) + (this.f22150e ? 1 : 0)) * 31) + this.f22151f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f22148c + "\", genre=\"" + this.f22147b + "\", bitrate=" + this.f22146a + ", metadataInterval=" + this.f22151f;
    }

    @Override // androidx.media3.common.m.b
    public final void w(l.a aVar) {
        String str = this.f22148c;
        if (str != null) {
            aVar.E = str;
        }
        String str2 = this.f22147b;
        if (str2 != null) {
            aVar.C = str2;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f22146a);
        parcel.writeString(this.f22147b);
        parcel.writeString(this.f22148c);
        parcel.writeString(this.f22149d);
        int i11 = y.f11361a;
        parcel.writeInt(this.f22150e ? 1 : 0);
        parcel.writeInt(this.f22151f);
    }

    public b(Parcel parcel) {
        this.f22146a = parcel.readInt();
        this.f22147b = parcel.readString();
        this.f22148c = parcel.readString();
        this.f22149d = parcel.readString();
        int i10 = y.f11361a;
        this.f22150e = parcel.readInt() != 0;
        this.f22151f = parcel.readInt();
    }
}
