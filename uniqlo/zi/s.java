package zi;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: QueueItEngineOptions.java */
/* loaded from: classes2.dex */
public final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f38489a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38490b;

    /* compiled from: QueueItEngineOptions.java */
    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator<s> {
        @Override // android.os.Parcelable.Creator
        public final s createFromParcel(Parcel parcel) {
            return new s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final s[] newArray(int i10) {
            return new s[i10];
        }
    }

    public s() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f38489a ? 1 : 0);
        parcel.writeString(this.f38490b);
    }

    public s(int i10) {
        this.f38489a = false;
        this.f38490b = "";
    }

    public s(Object obj) {
        this.f38489a = true;
        this.f38490b = "";
    }

    public s(Parcel parcel) {
        this.f38489a = parcel.readInt() != 0;
        this.f38490b = parcel.readString();
    }
}
