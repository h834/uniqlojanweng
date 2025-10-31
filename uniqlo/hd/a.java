package hd;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import w.h;

/* compiled from: ExtendableSavedState.java */
/* loaded from: classes2.dex */
public final class a extends f1.a {
    public static final Parcelable.Creator<a> CREATOR = new C0210a();

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final h<String, Bundle> f15783c;

    /* compiled from: ExtendableSavedState.java */
    /* renamed from: hd.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0210a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.ClassLoaderCreator
        @NonNull
        public final a createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final Object[] newArray(int i10) {
            return new a[i10];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(@NonNull Parcel parcel) {
            return new a(parcel, null);
        }
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f15783c = new h<>();
    }

    @NonNull
    public final String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f15783c + "}";
    }

    @Override // f1.a, android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeParcelable(this.f13459a, i10);
        h<String, Bundle> hVar = this.f15783c;
        int i11 = hVar.f33700c;
        parcel.writeInt(i11);
        String[] strArr = new String[i11];
        Bundle[] bundleArr = new Bundle[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = hVar.k(i12);
            bundleArr[i12] = hVar.o(i12);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f15783c = new h<>(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            this.f15783c.put(strArr[i10], bundleArr[i10]);
        }
    }
}
