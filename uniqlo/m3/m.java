package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;

/* compiled from: UrlLinkFrame.java */
/* loaded from: classes.dex */
public final class m extends h {
    public static final Parcelable.Creator<m> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23102b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23103c;

    /* compiled from: UrlLinkFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<m> {
        @Override // android.os.Parcelable.Creator
        public final m createFromParcel(Parcel parcel) {
            return new m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final m[] newArray(int i10) {
            return new m[i10];
        }
    }

    public m(String str, String str2, String str3) {
        super(str);
        this.f23102b = str2;
        this.f23103c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f23089a.equals(mVar.f23089a) && y.a(this.f23102b, mVar.f23102b) && y.a(this.f23103c, mVar.f23103c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int d5 = a0.a.d(this.f23089a, 527, 31);
        int i11 = 0;
        String str = this.f23102b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (d5 + i10) * 31;
        String str2 = this.f23103c;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return i12 + i11;
    }

    @Override // m3.h
    public final String toString() {
        return this.f23089a + ": url=" + this.f23103c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23089a);
        parcel.writeString(this.f23102b);
        parcel.writeString(this.f23103c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m(Parcel parcel) {
        super(r0);
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23102b = parcel.readString();
        this.f23103c = parcel.readString();
    }
}
