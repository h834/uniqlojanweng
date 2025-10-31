package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.h0;
import java.util.ArrayList;

/* compiled from: FragmentManagerState.java */
/* loaded from: classes.dex */
public final class j0 implements Parcelable {
    public static final Parcelable.Creator<j0> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    public ArrayList<String> f3469a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList<String> f3470b;

    /* renamed from: c, reason: collision with root package name */
    public b[] f3471c;

    /* renamed from: d, reason: collision with root package name */
    public int f3472d;

    /* renamed from: e, reason: collision with root package name */
    public String f3473e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList<String> f3474f;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<c> f3475i;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList<h0.n> f3476p;

    /* compiled from: FragmentManagerState.java */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<j0> {
        @Override // android.os.Parcelable.Creator
        public final j0 createFromParcel(Parcel parcel) {
            return new j0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final j0[] newArray(int i10) {
            return new j0[i10];
        }
    }

    public j0() {
        this.f3473e = null;
        this.f3474f = new ArrayList<>();
        this.f3475i = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f3469a);
        parcel.writeStringList(this.f3470b);
        parcel.writeTypedArray(this.f3471c, i10);
        parcel.writeInt(this.f3472d);
        parcel.writeString(this.f3473e);
        parcel.writeStringList(this.f3474f);
        parcel.writeTypedList(this.f3475i);
        parcel.writeTypedList(this.f3476p);
    }

    public j0(Parcel parcel) {
        this.f3473e = null;
        this.f3474f = new ArrayList<>();
        this.f3475i = new ArrayList<>();
        this.f3469a = parcel.createStringArrayList();
        this.f3470b = parcel.createStringArrayList();
        this.f3471c = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f3472d = parcel.readInt();
        this.f3473e = parcel.readString();
        this.f3474f = parcel.createStringArrayList();
        this.f3475i = parcel.createTypedArrayList(c.CREATOR);
        this.f3476p = parcel.createTypedArrayList(h0.n.CREATOR);
    }
}
