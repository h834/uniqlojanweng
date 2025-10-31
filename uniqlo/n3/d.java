package n3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.m;

/* compiled from: SmtaMetadataEntry.java */
/* loaded from: classes.dex */
public final class d implements m.b {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final float f23977a;

    /* renamed from: b, reason: collision with root package name */
    public final int f23978b;

    /* compiled from: SmtaMetadataEntry.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        public final d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(int i10, float f10) {
        this.f23977a = f10;
        this.f23978b = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f23977a == dVar.f23977a && this.f23978b == dVar.f23978b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f23977a).hashCode() + 527) * 31) + this.f23978b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f23977a + ", svcTemporalLayerCount=" + this.f23978b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(this.f23977a);
        parcel.writeInt(this.f23978b);
    }

    public d(Parcel parcel) {
        this.f23977a = parcel.readFloat();
        this.f23978b = parcel.readInt();
    }
}
