package m3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.l;
import d2.y;
import java.util.Arrays;

/* compiled from: ApicFrame.java */
/* loaded from: classes.dex */
public final class a extends h {
    public static final Parcelable.Creator<a> CREATOR = new C0307a();

    /* renamed from: b, reason: collision with root package name */
    public final String f23061b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23062c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23063d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f23064e;

    /* compiled from: ApicFrame.java */
    /* renamed from: m3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0307a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(int i10, String str, String str2, byte[] bArr) {
        super("APIC");
        this.f23061b = str;
        this.f23062c = str2;
        this.f23063d = i10;
        this.f23064e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f23063d == aVar.f23063d && y.a(this.f23061b, aVar.f23061b) && y.a(this.f23062c, aVar.f23062c) && Arrays.equals(this.f23064e, aVar.f23064e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = (527 + this.f23063d) * 31;
        int i12 = 0;
        String str = this.f23061b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = (i11 + i10) * 31;
        String str2 = this.f23062c;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return Arrays.hashCode(this.f23064e) + ((i13 + i12) * 31);
    }

    @Override // m3.h
    public final String toString() {
        return this.f23089a + ": mimeType=" + this.f23061b + ", description=" + this.f23062c;
    }

    @Override // androidx.media3.common.m.b
    public final void w(l.a aVar) {
        aVar.a(this.f23064e, this.f23063d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f23061b);
        parcel.writeString(this.f23062c);
        parcel.writeInt(this.f23063d);
        parcel.writeByteArray(this.f23064e);
    }

    public a(Parcel parcel) {
        super("APIC");
        String readString = parcel.readString();
        int i10 = y.f11361a;
        this.f23061b = readString;
        this.f23062c = parcel.readString();
        this.f23063d = parcel.readInt();
        this.f23064e = parcel.createByteArray();
    }
}
