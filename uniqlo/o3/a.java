package o3;

import android.os.Parcel;
import android.os.Parcelable;
import d2.y;

/* compiled from: PrivateCommand.java */
/* loaded from: classes.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new C0341a();

    /* renamed from: a, reason: collision with root package name */
    public final long f25546a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25547b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f25548c;

    /* compiled from: PrivateCommand.java */
    /* renamed from: o3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0341a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a(long j10, byte[] bArr, long j11) {
        this.f25546a = j11;
        this.f25547b = j10;
        this.f25548c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f25546a);
        parcel.writeLong(this.f25547b);
        parcel.writeByteArray(this.f25548c);
    }

    public a(Parcel parcel) {
        this.f25546a = parcel.readLong();
        this.f25547b = parcel.readLong();
        byte[] createByteArray = parcel.createByteArray();
        int i10 = y.f11361a;
        this.f25548c = createByteArray;
    }
}
