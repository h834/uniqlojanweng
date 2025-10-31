package com.google.gson.internal.sql;

import jh.x;

/* compiled from: SqlTypesSupport.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f10312a;

    /* renamed from: b, reason: collision with root package name */
    public static final x f10313b;

    /* renamed from: c, reason: collision with root package name */
    public static final x f10314c;

    /* renamed from: d, reason: collision with root package name */
    public static final x f10315d;

    /* compiled from: SqlTypesSupport.java */
    /* renamed from: com.google.gson.internal.sql.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0129a extends androidx.fragment.app.x {
    }

    /* compiled from: SqlTypesSupport.java */
    /* loaded from: classes2.dex */
    public class b extends androidx.fragment.app.x {
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f10312a = z10;
        if (z10) {
            f10313b = SqlDateTypeAdapter.f10306b;
            f10314c = SqlTimeTypeAdapter.f10308b;
            f10315d = SqlTimestampTypeAdapter.f10310b;
        } else {
            f10313b = null;
            f10314c = null;
            f10315d = null;
        }
    }
}
