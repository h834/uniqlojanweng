package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new q0();

    /* renamed from: a, reason: collision with root package name */
    public final r f31584a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f31585b;

    /* renamed from: c, reason: collision with root package name */
    public final c f31586c;

    /* renamed from: d, reason: collision with root package name */
    public final v0 f31587d;

    public b(r rVar, t0 t0Var, c cVar, v0 v0Var) {
        this.f31584a = rVar;
        this.f31585b = t0Var;
        this.f31586c = cVar;
        this.f31587d = v0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f31584a, bVar.f31584a) || !com.google.android.gms.common.internal.p.a(this.f31585b, bVar.f31585b) || !com.google.android.gms.common.internal.p.a(this.f31586c, bVar.f31586c) || !com.google.android.gms.common.internal.p.a(this.f31587d, bVar.f31587d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31584a, this.f31585b, this.f31586c, this.f31587d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f31584a, i10, false);
        gb.b.l(parcel, 2, this.f31585b, i10, false);
        gb.b.l(parcel, 3, this.f31586c, i10, false);
        gb.b.l(parcel, 4, this.f31587d, i10, false);
        gb.b.s(r10, parcel);
    }
}
