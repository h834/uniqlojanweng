package a2;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: StreamKey.java */
/* loaded from: classes.dex */
public final class o implements Comparable<o>, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int f165a;

    /* renamed from: b, reason: collision with root package name */
    public final int f166b;

    /* renamed from: c, reason: collision with root package name */
    public final int f167c;

    /* compiled from: StreamKey.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<o> {
        @Override // android.os.Parcelable.Creator
        public final o createFromParcel(Parcel parcel) {
            return new o(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o() {
        this.f165a = -1;
        this.f166b = -1;
        this.f167c = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(o oVar) {
        o oVar2 = oVar;
        int i10 = this.f165a - oVar2.f165a;
        if (i10 == 0) {
            int i11 = this.f166b - oVar2.f166b;
            if (i11 == 0) {
                return this.f167c - oVar2.f167c;
            }
            return i11;
        }
        return i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f165a == oVar.f165a && this.f166b == oVar.f166b && this.f167c == oVar.f167c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f165a * 31) + this.f166b) * 31) + this.f167c;
    }

    public final String toString() {
        return this.f165a + "." + this.f166b + "." + this.f167c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f165a);
        parcel.writeInt(this.f166b);
        parcel.writeInt(this.f167c);
    }

    public o(Parcel parcel) {
        this.f165a = parcel.readInt();
        this.f166b = parcel.readInt();
        this.f167c = parcel.readInt();
    }
}
