package bc;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class b extends gb.a implements com.google.android.gms.common.api.g {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f6694a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6695b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f6696c;

    public b() {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.g
    public final Status getStatus() {
        if (this.f6695b == 0) {
            return Status.f8485e;
        }
        return Status.f8489q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f6694a);
        gb.b.g(parcel, 2, this.f6695b);
        gb.b.l(parcel, 3, this.f6696c, i10, false);
        gb.b.s(r10, parcel);
    }

    public b(int i10, int i11, Intent intent) {
        this.f6694a = i10;
        this.f6695b = i11;
        this.f6696c = intent;
    }
}
