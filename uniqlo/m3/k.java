package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;
import java.util.Arrays;

/* compiled from: PrivFrame.java */
/* loaded from: classes.dex */
public final class k extends h {
    public static final Parcelable.Creator<k> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23098b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f23099c;

    /* compiled from: PrivFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<k> {
        @Override // android.os.Parcelable.Creator
        public final k createFromParcel(Parcel parcel) {
            return new k(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final k[] newArray(int i10) {
            return new k[i10];
        }
    }

    public k(String str, byte[] bArr) {
        super("PRIV");
        this.f23098b = str;
        this.f23099c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        if (y.a(this.f23098b, kVar.f23098b) && Arrays.equals(this.f23099c, kVar.f23099c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        String str = this.f23098b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return Arrays.hashCode(this.f23099c) + ((527 + i10) * 31);
    }

    @Override // m3.h
    public final String toString() {
        return this.f23089a + ": owner=" + this.f23098b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23098b);
        parcel.writeByteArray(this.f23099c);
    }

    public k(Parcel parcel) {
        super("PRIV");
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23098b = readString;
        this.f23099c = parcel.createByteArray();
    }
}
