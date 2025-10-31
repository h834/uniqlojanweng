package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import cb.d;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import gb.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sa.l;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInOptions extends gb.a implements a.d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: t, reason: collision with root package name */
    @NonNull
    public static final GoogleSignInOptions f8445t;

    @NonNull
    public static final Scope u;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public static final Scope f8446v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public static final Scope f8447w;

    /* renamed from: x, reason: collision with root package name */
    public static final l f8448x;

    /* renamed from: a, reason: collision with root package name */
    public final int f8449a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f8450b;

    /* renamed from: c, reason: collision with root package name */
    public final Account f8451c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8452d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8453e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8454f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8455i;

    /* renamed from: p, reason: collision with root package name */
    public final String f8456p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f8457q;

    /* renamed from: r, reason: collision with root package name */
    public final String f8458r;

    /* renamed from: s, reason: collision with root package name */
    public final Map f8459s;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        u = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f8446v = scope3;
        f8447w = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f8447w)) {
            Scope scope4 = f8446v;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f8445t = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, hashMap, null);
        HashSet hashSet2 = new HashSet();
        HashMap hashMap2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f8447w)) {
            Scope scope5 = f8446v;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, hashMap2, null);
        CREATOR = new d();
        f8448x = new l();
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, Map map, String str3) {
        this.f8449a = i10;
        this.f8450b = arrayList;
        this.f8451c = account;
        this.f8452d = z10;
        this.f8453e = z11;
        this.f8454f = z12;
        this.f8455i = str;
        this.f8456p = str2;
        this.f8457q = new ArrayList(map.values());
        this.f8459s = map;
        this.f8458r = str3;
    }

    public static GoogleSignInOptions X(String str) {
        String str2;
        Account account;
        String str3;
        String str4 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        if (jSONObject.has("accountName")) {
            str2 = jSONObject.optString("accountName");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            account = new Account(str2, "com.google");
        } else {
            account = null;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        boolean z10 = jSONObject.getBoolean("idTokenRequested");
        boolean z11 = jSONObject.getBoolean("serverAuthRequested");
        boolean z12 = jSONObject.getBoolean("forceCodeForRefreshToken");
        if (jSONObject.has("serverClientId")) {
            str3 = jSONObject.optString("serverClientId");
        } else {
            str3 = null;
        }
        if (jSONObject.has("hostedDomain")) {
            str4 = jSONObject.optString("hostedDomain");
        }
        return new GoogleSignInOptions(3, arrayList, account, z10, z11, z12, str3, str4, new HashMap(), null);
    }

    public static HashMap Y(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                db.a aVar = (db.a) it.next();
                hashMap.put(Integer.valueOf(aVar.f11910b), aVar);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        String str = this.f8455i;
        ArrayList arrayList = this.f8450b;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            if (this.f8457q.isEmpty()) {
                ArrayList arrayList2 = googleSignInOptions.f8457q;
                ArrayList arrayList3 = googleSignInOptions.f8450b;
                if (arrayList2.isEmpty() && arrayList.size() == new ArrayList(arrayList3).size() && arrayList.containsAll(new ArrayList(arrayList3))) {
                    Account account = this.f8451c;
                    Account account2 = googleSignInOptions.f8451c;
                    if (account != null ? account.equals(account2) : account2 == null) {
                        boolean isEmpty = TextUtils.isEmpty(str);
                        String str2 = googleSignInOptions.f8455i;
                        if (isEmpty) {
                            if (TextUtils.isEmpty(str2)) {
                            }
                        } else if (!str.equals(str2)) {
                        }
                        if (this.f8454f == googleSignInOptions.f8454f && this.f8452d == googleSignInOptions.f8452d && this.f8453e == googleSignInOptions.f8453e) {
                            if (TextUtils.equals(this.f8458r, googleSignInOptions.f8458r)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (ClassCastException unused) {
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f8450b;
        int size = arrayList2.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((Scope) arrayList2.get(i11)).f8484b);
        }
        Collections.sort(arrayList);
        int hashCode3 = (arrayList.hashCode() + (1 * 31)) * 31;
        Account account = this.f8451c;
        if (account == null) {
            hashCode = 0;
        } else {
            hashCode = account.hashCode();
        }
        int i12 = (hashCode3 + hashCode) * 31;
        String str = this.f8455i;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i13 = (((((((i12 + hashCode2) * 31) + (this.f8454f ? 1 : 0)) * 31) + (this.f8452d ? 1 : 0)) * 31) + (this.f8453e ? 1 : 0)) * 31;
        String str2 = this.f8458r;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i13 + i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.f8449a);
        b.q(parcel, 2, new ArrayList(this.f8450b), false);
        b.l(parcel, 3, this.f8451c, i10, false);
        b.a(parcel, 4, this.f8452d);
        b.a(parcel, 5, this.f8453e);
        b.a(parcel, 6, this.f8454f);
        b.m(parcel, 7, this.f8455i, false);
        b.m(parcel, 8, this.f8456p, false);
        b.q(parcel, 9, this.f8457q, false);
        b.m(parcel, 10, this.f8458r, false);
        b.s(r10, parcel);
    }

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final HashSet f8460a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f8461b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f8462c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f8463d;

        /* renamed from: e, reason: collision with root package name */
        public final String f8464e;

        /* renamed from: f, reason: collision with root package name */
        public final Account f8465f;

        /* renamed from: g, reason: collision with root package name */
        public final String f8466g;
        public final HashMap h;

        /* renamed from: i, reason: collision with root package name */
        public String f8467i;

        public a() {
            this.f8460a = new HashSet();
            this.h = new HashMap();
        }

        @NonNull
        public final GoogleSignInOptions a() {
            Scope scope = GoogleSignInOptions.f8447w;
            HashSet hashSet = this.f8460a;
            if (hashSet.contains(scope)) {
                Scope scope2 = GoogleSignInOptions.f8446v;
                if (hashSet.contains(scope2)) {
                    hashSet.remove(scope2);
                }
            }
            if (this.f8463d && (this.f8465f == null || !hashSet.isEmpty())) {
                hashSet.add(GoogleSignInOptions.u);
            }
            return new GoogleSignInOptions(3, new ArrayList(hashSet), this.f8465f, this.f8463d, this.f8461b, this.f8462c, this.f8464e, this.f8466g, this.h, this.f8467i);
        }

        public a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f8460a = new HashSet();
            this.h = new HashMap();
            r.j(googleSignInOptions);
            this.f8460a = new HashSet(googleSignInOptions.f8450b);
            this.f8461b = googleSignInOptions.f8453e;
            this.f8462c = googleSignInOptions.f8454f;
            this.f8463d = googleSignInOptions.f8452d;
            this.f8464e = googleSignInOptions.f8455i;
            this.f8465f = googleSignInOptions.f8451c;
            this.f8466g = googleSignInOptions.f8456p;
            this.h = GoogleSignInOptions.Y(googleSignInOptions.f8457q);
            this.f8467i = googleSignInOptions.f8458r;
        }
    }
}
