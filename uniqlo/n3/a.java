package n3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.m;
import d2.y;
import java.util.Arrays;

/* compiled from: MdtaMetadataEntry.java */
/* loaded from: classes.dex */
public final class a implements m.b {
    public static final Parcelable.Creator<a> CREATOR = new C0319a();

    /* renamed from: a, reason: collision with root package name */
    public final String f23964a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f23965b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23966c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23967d;

    /* compiled from: MdtaMetadataEntry.java */
    /* renamed from: n3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0319a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(String str, byte[] bArr, int i10, int i11) {
        this.f23964a = str;
        this.f23965b = bArr;
        this.f23966c = i10;
        this.f23967d = i11;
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
        if (this.f23964a.equals(aVar.f23964a) && Arrays.equals(this.f23965b, aVar.f23965b) && this.f23966c == aVar.f23966c && this.f23967d == aVar.f23967d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f23965b) + a0.a.d(this.f23964a, 527, 31)) * 31) + this.f23966c) * 31) + this.f23967d;
    }

    public final String toString() {
        return "mdta: key=" + this.f23964a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23964a);
        parcel.writeByteArray(this.f23965b);
        parcel.writeInt(this.f23966c);
        parcel.writeInt(this.f23967d);
    }

    public a(Parcel parcel) {
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23964a = readString;
        this.f23965b = parcel.createByteArray();
        this.f23966c = parcel.readInt();
        this.f23967d = parcel.readInt();
    }
}
