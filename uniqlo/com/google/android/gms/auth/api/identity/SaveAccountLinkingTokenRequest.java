package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import gb.a;
import gb.b;
import java.util.Arrays;
import java.util.List;
import za.y;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public class SaveAccountLinkingTokenRequest extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f8427a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8428b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8429c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8430d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8431e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8432f;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i10) {
        this.f8427a = pendingIntent;
        this.f8428b = str;
        this.f8429c = str2;
        this.f8430d = list;
        this.f8431e = str3;
        this.f8432f = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        List list = this.f8430d;
        if (list.size() != saveAccountLinkingTokenRequest.f8430d.size() || !list.containsAll(saveAccountLinkingTokenRequest.f8430d) || !p.a(this.f8427a, saveAccountLinkingTokenRequest.f8427a) || !p.a(this.f8428b, saveAccountLinkingTokenRequest.f8428b) || !p.a(this.f8429c, saveAccountLinkingTokenRequest.f8429c) || !p.a(this.f8431e, saveAccountLinkingTokenRequest.f8431e) || this.f8432f != saveAccountLinkingTokenRequest.f8432f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8427a, this.f8428b, this.f8429c, this.f8430d, this.f8431e});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.l(parcel, 1, this.f8427a, i10, false);
        b.m(parcel, 2, this.f8428b, false);
        b.m(parcel, 3, this.f8429c, false);
        b.o(parcel, 4, this.f8430d);
        b.m(parcel, 5, this.f8431e, false);
        b.g(parcel, 6, this.f8432f);
        b.s(r10, parcel);
    }
}
