package m3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;
import java.util.Arrays;

/* compiled from: MlltFrame.java */
/* loaded from: classes.dex */
public final class j extends h {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final int f23093b;

    /* renamed from: c, reason: collision with root package name */
    public final int f23094c;

    /* renamed from: d, reason: collision with root package name */
    public final int f23095d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f23096e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f23097f;

    /* compiled from: MlltFrame.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<j> {
        @Override // android.os.Parcelable.Creator
        public final j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f23093b = i10;
        this.f23094c = i11;
        this.f23095d = i12;
        this.f23096e = iArr;
        this.f23097f = iArr2;
    }

    @Override // m3.h, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f23093b == jVar.f23093b && this.f23094c == jVar.f23094c && this.f23095d == jVar.f23095d && Arrays.equals(this.f23096e, jVar.f23096e) && Arrays.equals(this.f23097f, jVar.f23097f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f23097f) + ((Arrays.hashCode(this.f23096e) + ((((((527 + this.f23093b) * 31) + this.f23094c) * 31) + this.f23095d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f23093b);
        parcel.writeInt(this.f23094c);
        parcel.writeInt(this.f23095d);
        parcel.writeIntArray(this.f23096e);
        parcel.writeIntArray(this.f23097f);
    }

    public j(Parcel parcel) {
        super("MLLT");
        this.f23093b = parcel.readInt();
        this.f23094c = parcel.readInt();
        this.f23095d = parcel.readInt();
        int[] createIntArray = parcel.createIntArray();
        int i10 = y.f11361a;
        this.f23096e = createIntArray;
        this.f23097f = parcel.createIntArray();
    }
}
