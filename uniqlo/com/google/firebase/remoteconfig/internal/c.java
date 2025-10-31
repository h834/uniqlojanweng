package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;

/* compiled from: ConfigMetadataClient.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final Date f10154e = new Date(-1);

    /* renamed from: f, reason: collision with root package name */
    public static final Date f10155f = new Date(-1);

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f10156a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10157b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Object f10158c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final Object f10159d = new Object();

    /* compiled from: ConfigMetadataClient.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f10160a;

        /* renamed from: b, reason: collision with root package name */
        public final Date f10161b;

        public a(int i10, Date date) {
            this.f10160a = i10;
            this.f10161b = date;
        }
    }

    /* compiled from: ConfigMetadataClient.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f10162a;

        /* renamed from: b, reason: collision with root package name */
        public final Date f10163b;

        public b(int i10, Date date) {
            this.f10162a = i10;
            this.f10163b = date;
        }
    }

    public c(SharedPreferences sharedPreferences) {
        this.f10156a = sharedPreferences;
    }

    public final a a() {
        a aVar;
        synchronized (this.f10158c) {
            aVar = new a(this.f10156a.getInt("num_failed_fetches", 0), new Date(this.f10156a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public final b b() {
        b bVar;
        synchronized (this.f10159d) {
            bVar = new b(this.f10156a.getInt("num_failed_realtime_streams", 0), new Date(this.f10156a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    public final void c(int i10, Date date) {
        synchronized (this.f10158c) {
            this.f10156a.edit().putInt("num_failed_fetches", i10).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public final void d(int i10, Date date) {
        synchronized (this.f10159d) {
            this.f10156a.edit().putInt("num_failed_realtime_streams", i10).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }
}
