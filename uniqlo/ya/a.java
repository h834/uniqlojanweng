package ya;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.auth.api.credentials.CredentialPickerConfig;
import com.google.android.gms.common.internal.r;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@Deprecated
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    public final int f36740a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f36741b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f36742c;

    /* renamed from: d, reason: collision with root package name */
    public final CredentialPickerConfig f36743d;

    /* renamed from: e, reason: collision with root package name */
    public final CredentialPickerConfig f36744e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f36745f;

    /* renamed from: i, reason: collision with root package name */
    public final String f36746i;

    /* renamed from: p, reason: collision with root package name */
    public final String f36747p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f36748q;

    public a(int i10, boolean z10, String[] strArr, CredentialPickerConfig credentialPickerConfig, CredentialPickerConfig credentialPickerConfig2, boolean z11, String str, String str2, boolean z12) {
        this.f36740a = i10;
        this.f36741b = z10;
        r.j(strArr);
        this.f36742c = strArr;
        this.f36743d = credentialPickerConfig == null ? new CredentialPickerConfig(2, 1, false, true, false) : credentialPickerConfig;
        this.f36744e = credentialPickerConfig2 == null ? new CredentialPickerConfig(2, 1, false, true, false) : credentialPickerConfig2;
        if (i10 < 3) {
            this.f36745f = true;
            this.f36746i = null;
            this.f36747p = null;
        } else {
            this.f36745f = z11;
            this.f36746i = str;
            this.f36747p = str2;
        }
        this.f36748q = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f36741b);
        gb.b.n(parcel, 2, this.f36742c, false);
        gb.b.l(parcel, 3, this.f36743d, i10, false);
        gb.b.l(parcel, 4, this.f36744e, i10, false);
        gb.b.a(parcel, 5, this.f36745f);
        gb.b.m(parcel, 6, this.f36746i, false);
        gb.b.m(parcel, 7, this.f36747p, false);
        gb.b.a(parcel, 8, this.f36748q);
        gb.b.g(parcel, CloseCodes.NORMAL_CLOSURE, this.f36740a);
        gb.b.s(r10, parcel);
    }
}
