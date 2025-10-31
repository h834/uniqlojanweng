package ua;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class c extends gb.a {

    @NonNull
    public static final Parcelable.Creator<c> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    public final int f32478a;

    /* renamed from: b, reason: collision with root package name */
    public final List f32479b;

    public c(int i10, ArrayList arrayList) {
        this.f32478a = i10;
        r.j(arrayList);
        this.f32479b = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f32478a);
        gb.b.q(parcel, 2, this.f32479b, false);
        gb.b.s(r10, parcel);
    }
}
