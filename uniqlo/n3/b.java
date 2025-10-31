package n3;

import ac.g;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.m;

/* compiled from: MotionPhotoMetadata.java */
/* loaded from: classes.dex */
public final class b implements m.b {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final long f23968a;

    /* renamed from: b, reason: collision with root package name */
    public final long f23969b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23970c;

    /* renamed from: d, reason: collision with root package name */
    public final long f23971d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23972e;

    /* compiled from: MotionPhotoMetadata.java */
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

    public b(long j10, long j11, long j12, long j13, long j14) {
        this.f23968a = j10;
        this.f23969b = j11;
        this.f23970c = j12;
        this.f23971d = j13;
        this.f23972e = j14;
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
        if (this.f23968a == bVar.f23968a && this.f23969b == bVar.f23969b && this.f23970c == bVar.f23970c && this.f23971d == bVar.f23971d && this.f23972e == bVar.f23972e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return g.q(this.f23972e) + ((g.q(this.f23971d) + ((g.q(this.f23970c) + ((g.q(this.f23969b) + ((g.q(this.f23968a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f23968a + ", photoSize=" + this.f23969b + ", photoPresentationTimestampUs=" + this.f23970c + ", videoStartPosition=" + this.f23971d + ", videoSize=" + this.f23972e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(this.f23968a);
        parcel.writeLong(this.f23969b);
        parcel.writeLong(this.f23970c);
        parcel.writeLong(this.f23971d);
        parcel.writeLong(this.f23972e);
    }

    public b(Parcel parcel) {
        this.f23968a = parcel.readLong();
        this.f23969b = parcel.readLong();
        this.f23970c = parcel.readLong();
        this.f23971d = parcel.readLong();
        this.f23972e = parcel.readLong();
    }
}
