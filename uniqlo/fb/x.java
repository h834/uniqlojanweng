package fb;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import pb.a;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class x extends gb.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    public final String f13717a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13718b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13719c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f13720d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13721e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13722f;

    public x(String str, boolean z10, boolean z11, IBinder iBinder, boolean z12, boolean z13) {
        this.f13717a = str;
        this.f13718b = z10;
        this.f13719c = z11;
        this.f13720d = (Context) pb.b.c(a.AbstractBinderC0370a.b(iBinder));
        this.f13721e = z12;
        this.f13722f = z13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f13717a, false);
        gb.b.a(parcel, 2, this.f13718b);
        gb.b.a(parcel, 3, this.f13719c);
        gb.b.f(parcel, 4, new pb.b(this.f13720d));
        gb.b.a(parcel, 5, this.f13721e);
        gb.b.a(parcel, 6, this.f13722f);
        gb.b.s(r10, parcel);
    }
}
