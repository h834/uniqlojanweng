package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: FragmentState.java */
/* loaded from: classes.dex */
public final class o0 implements Parcelable {
    public static final Parcelable.Creator<o0> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public final String f3517a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3518b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3519c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3520d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3521e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3522f;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3523i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f3524p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f3525q;

    /* renamed from: r, reason: collision with root package name */
    public final Bundle f3526r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f3527s;

    /* renamed from: t, reason: collision with root package name */
    public final int f3528t;
    public Bundle u;

    /* compiled from: FragmentState.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<o0> {
        @Override // android.os.Parcelable.Creator
        public final o0 createFromParcel(Parcel parcel) {
            return new o0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final o0[] newArray(int i10) {
            return new o0[i10];
        }
    }

    public o0(Fragment fragment) {
        this.f3517a = fragment.getClass().getName();
        this.f3518b = fragment.f3301f;
        this.f3519c = fragment.f3308v;
        this.f3520d = fragment.E;
        this.f3521e = fragment.F;
        this.f3522f = fragment.G;
        this.f3523i = fragment.J;
        this.f3524p = fragment.u;
        this.f3525q = fragment.I;
        this.f3526r = fragment.f3302i;
        this.f3527s = fragment.H;
        this.f3528t = fragment.V.ordinal();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f3517a);
        sb2.append(" (");
        sb2.append(this.f3518b);
        sb2.append(")}:");
        if (this.f3519c) {
            sb2.append(" fromLayout");
        }
        int i10 = this.f3521e;
        if (i10 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i10));
        }
        String str = this.f3522f;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f3523i) {
            sb2.append(" retainInstance");
        }
        if (this.f3524p) {
            sb2.append(" removing");
        }
        if (this.f3525q) {
            sb2.append(" detached");
        }
        if (this.f3527s) {
            sb2.append(" hidden");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f3517a);
        parcel.writeString(this.f3518b);
        parcel.writeInt(this.f3519c ? 1 : 0);
        parcel.writeInt(this.f3520d);
        parcel.writeInt(this.f3521e);
        parcel.writeString(this.f3522f);
        parcel.writeInt(this.f3523i ? 1 : 0);
        parcel.writeInt(this.f3524p ? 1 : 0);
        parcel.writeInt(this.f3525q ? 1 : 0);
        parcel.writeBundle(this.f3526r);
        parcel.writeInt(this.f3527s ? 1 : 0);
        parcel.writeBundle(this.u);
        parcel.writeInt(this.f3528t);
    }

    public o0(Parcel parcel) {
        this.f3517a = parcel.readString();
        this.f3518b = parcel.readString();
        this.f3519c = parcel.readInt() != 0;
        this.f3520d = parcel.readInt();
        this.f3521e = parcel.readInt();
        this.f3522f = parcel.readString();
        this.f3523i = parcel.readInt() != 0;
        this.f3524p = parcel.readInt() != 0;
        this.f3525q = parcel.readInt() != 0;
        this.f3526r = parcel.readBundle();
        this.f3527s = parcel.readInt() != 0;
        this.u = parcel.readBundle();
        this.f3528t = parcel.readInt();
    }
}
