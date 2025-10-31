package k3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.l;
import androidx.media3.common.m;
import d2.q;
import d2.y;
import java.util.Arrays;
import wd.d;

/* compiled from: PictureFrame.java */
/* loaded from: classes.dex */
public final class a implements m.b {
    public static final Parcelable.Creator<a> CREATOR = new C0268a();

    /* renamed from: a, reason: collision with root package name */
    public final int f20577a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20578b;

    /* renamed from: c, reason: collision with root package name */
    public final String f20579c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20580d;

    /* renamed from: e, reason: collision with root package name */
    public final int f20581e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20582f;

    /* renamed from: i, reason: collision with root package name */
    public final int f20583i;

    /* renamed from: p, reason: collision with root package name */
    public final byte[] f20584p;

    /* compiled from: PictureFrame.java */
    /* renamed from: k3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0268a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f20577a = i10;
        this.f20578b = str;
        this.f20579c = str2;
        this.f20580d = i11;
        this.f20581e = i12;
        this.f20582f = i13;
        this.f20583i = i14;
        this.f20584p = bArr;
    }

    public static a a(q qVar) {
        int f10 = qVar.f();
        String t7 = qVar.t(qVar.f(), d.f34168a);
        String s10 = qVar.s(qVar.f());
        int f11 = qVar.f();
        int f12 = qVar.f();
        int f13 = qVar.f();
        int f14 = qVar.f();
        int f15 = qVar.f();
        byte[] bArr = new byte[f15];
        qVar.d(bArr, 0, f15);
        return new a(f10, t7, s10, f11, f12, f13, f14, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f20577a == aVar.f20577a && this.f20578b.equals(aVar.f20578b) && this.f20579c.equals(aVar.f20579c) && this.f20580d == aVar.f20580d && this.f20581e == aVar.f20581e && this.f20582f == aVar.f20582f && this.f20583i == aVar.f20583i && Arrays.equals(this.f20584p, aVar.f20584p)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f20584p) + ((((((((a0.a.d(this.f20579c, a0.a.d(this.f20578b, (this.f20577a + 527) * 31, 31), 31) + this.f20580d) * 31) + this.f20581e) * 31) + this.f20582f) * 31) + this.f20583i) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f20578b + ", description=" + this.f20579c;
    }

    @Override // androidx.media3.common.m.b
    public final void w(l.a aVar) {
        aVar.a(this.f20584p, this.f20577a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20577a);
        parcel.writeString(this.f20578b);
        parcel.writeString(this.f20579c);
        parcel.writeInt(this.f20580d);
        parcel.writeInt(this.f20581e);
        parcel.writeInt(this.f20582f);
        parcel.writeInt(this.f20583i);
        parcel.writeByteArray(this.f20584p);
    }

    public a(Parcel parcel) {
        this.f20577a = parcel.readInt();
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f20578b = readString;
        this.f20579c = parcel.readString();
        this.f20580d = parcel.readInt();
        this.f20581e = parcel.readInt();
        this.f20582f = parcel.readInt();
        this.f20583i = parcel.readInt();
        this.f20584p = parcel.createByteArray();
    }
}
