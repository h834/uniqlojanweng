package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import gb.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import ya.b;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
@Deprecated
/* loaded from: classes.dex */
public class Credential extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Credential> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    public final String f8397a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8398b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f8399c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8400d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8401e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8402f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8403i;

    /* renamed from: p, reason: collision with root package name */
    public final String f8404p;

    public Credential(String str, String str2, Uri uri, ArrayList arrayList, String str3, String str4, String str5, String str6) {
        List unmodifiableList;
        Boolean bool;
        boolean z10;
        if (str != null) {
            String trim = str.trim();
            r.g("credential identifier cannot be empty", trim);
            if (str3 != null && TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("Password must not be empty if set");
            }
            if (str4 != null) {
                if (TextUtils.isEmpty(str4)) {
                    bool = Boolean.FALSE;
                } else {
                    Uri parse = Uri.parse(str4);
                    if (parse.isAbsolute() && parse.isHierarchical() && !TextUtils.isEmpty(parse.getScheme()) && !TextUtils.isEmpty(parse.getAuthority())) {
                        if (!"http".equalsIgnoreCase(parse.getScheme()) && !"https".equalsIgnoreCase(parse.getScheme())) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        bool = Boolean.valueOf(z10);
                    } else {
                        bool = Boolean.FALSE;
                    }
                }
                if (!bool.booleanValue()) {
                    throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
                }
            }
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
            }
            if (str2 != null && TextUtils.isEmpty(str2.trim())) {
                str2 = null;
            }
            this.f8398b = str2;
            this.f8399c = uri;
            if (arrayList == null) {
                unmodifiableList = Collections.emptyList();
            } else {
                unmodifiableList = Collections.unmodifiableList(arrayList);
            }
            this.f8400d = unmodifiableList;
            this.f8397a = trim;
            this.f8401e = str3;
            this.f8402f = str4;
            this.f8403i = str5;
            this.f8404p = str6;
            return;
        }
        throw new NullPointerException("credential identifier cannot be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        if (TextUtils.equals(this.f8397a, credential.f8397a) && TextUtils.equals(this.f8398b, credential.f8398b) && p.a(this.f8399c, credential.f8399c) && TextUtils.equals(this.f8401e, credential.f8401e) && TextUtils.equals(this.f8402f, credential.f8402f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8397a, this.f8398b, this.f8399c, this.f8401e, this.f8402f});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f8397a, false);
        gb.b.m(parcel, 2, this.f8398b, false);
        gb.b.l(parcel, 3, this.f8399c, i10, false);
        gb.b.q(parcel, 4, this.f8400d, false);
        gb.b.m(parcel, 5, this.f8401e, false);
        gb.b.m(parcel, 6, this.f8402f, false);
        gb.b.m(parcel, 9, this.f8403i, false);
        gb.b.m(parcel, 10, this.f8404p, false);
        gb.b.s(r10, parcel);
    }
}
