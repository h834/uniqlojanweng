package com.google.android.gms.common.internal;

import android.accounts.Account;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Account f8689a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f8690b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f8691c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f8692d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8693e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8694f;

    /* renamed from: g, reason: collision with root package name */
    public final ac.a f8695g;
    public Integer h;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public Account f8696a;

        /* renamed from: b, reason: collision with root package name */
        public w.d f8697b;

        /* renamed from: c, reason: collision with root package name */
        public String f8698c;

        /* renamed from: d, reason: collision with root package name */
        public String f8699d;
    }

    public e(Account account, @NonNull w.d dVar, @NonNull String str, @NonNull String str2) {
        Set unmodifiableSet;
        ac.a aVar = ac.a.f447a;
        this.f8689a = account;
        if (dVar == null) {
            unmodifiableSet = Collections.emptySet();
        } else {
            unmodifiableSet = Collections.unmodifiableSet(dVar);
        }
        this.f8690b = unmodifiableSet;
        Map emptyMap = Collections.emptyMap();
        this.f8692d = emptyMap;
        this.f8693e = str;
        this.f8694f = str2;
        this.f8695g = aVar;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = emptyMap.values().iterator();
        while (it.hasNext()) {
            ((z) it.next()).getClass();
            hashSet.addAll(null);
        }
        this.f8691c = Collections.unmodifiableSet(hashSet);
    }
}
