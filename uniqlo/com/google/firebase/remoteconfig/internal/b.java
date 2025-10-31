package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.b;
import com.google.firebase.remoteconfig.internal.c;
import i2.y;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ka.g;

/* compiled from: ConfigFetchHandler.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: i, reason: collision with root package name */
    public static final long f10142i = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f10143j = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: a, reason: collision with root package name */
    public final gg.c f10144a;

    /* renamed from: b, reason: collision with root package name */
    public final fg.b<je.a> f10145b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f10146c;

    /* renamed from: d, reason: collision with root package name */
    public final Random f10147d;

    /* renamed from: e, reason: collision with root package name */
    public final bh.b f10148e;

    /* renamed from: f, reason: collision with root package name */
    public final ConfigFetchHttpClient f10149f;

    /* renamed from: g, reason: collision with root package name */
    public final c f10150g;
    public final Map<String, String> h;

    /* compiled from: ConfigFetchHandler.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f10151a;

        /* renamed from: b, reason: collision with root package name */
        public final bh.c f10152b;

        /* renamed from: c, reason: collision with root package name */
        public final String f10153c;

        public a(int i10, bh.c cVar, String str) {
            this.f10151a = i10;
            this.f10152b = cVar;
            this.f10153c = str;
        }
    }

    /* compiled from: ConfigFetchHandler.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0127b {
        BASE("BASE"),
        REALTIME("REALTIME");

        private final String value;

        EnumC0127b(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    public b(gg.c cVar, fg.b bVar, ScheduledExecutorService scheduledExecutorService, Random random, bh.b bVar2, ConfigFetchHttpClient configFetchHttpClient, c cVar2, HashMap hashMap) {
        this.f10144a = cVar;
        this.f10145b = bVar;
        this.f10146c = scheduledExecutorService;
        this.f10147d = random;
        this.f10148e = bVar2;
        this.f10149f = configFetchHttpClient;
        this.f10150g = cVar2;
        this.h = hashMap;
    }

    public final Task<a> a(long j10) {
        HashMap hashMap = new HashMap(this.h);
        hashMap.put("X-Firebase-RC-Fetch-Type", EnumC0127b.BASE.getValue() + "/1");
        return this.f10148e.b().continueWithTask(this.f10146c, new g(this, j10, hashMap));
    }

    public final a b(String str, String str2, Date date, Map<String, String> map) {
        boolean z10;
        String str3;
        Long l10;
        boolean z11 = false;
        try {
            HttpURLConnection b9 = this.f10149f.b();
            ConfigFetchHttpClient configFetchHttpClient = this.f10149f;
            HashMap e10 = e();
            String string = this.f10150g.f10156a.getString("last_fetch_etag", null);
            je.a aVar = this.f10145b.get();
            if (aVar == null) {
                l10 = null;
            } else {
                l10 = (Long) aVar.b(true).get("_fot");
            }
            a fetch = configFetchHttpClient.fetch(b9, str, str2, e10, string, map, l10, date);
            bh.c cVar = fetch.f10152b;
            if (cVar != null) {
                c cVar2 = this.f10150g;
                long j10 = cVar.f6787f;
                synchronized (cVar2.f10157b) {
                    cVar2.f10156a.edit().putLong("last_template_version", j10).apply();
                }
            }
            String str4 = fetch.f10153c;
            if (str4 != null) {
                c cVar3 = this.f10150g;
                synchronized (cVar3.f10157b) {
                    cVar3.f10156a.edit().putString("last_fetch_etag", str4).apply();
                }
            }
            this.f10150g.c(0, c.f10155f);
            return fetch;
        } catch (FirebaseRemoteConfigServerException e11) {
            int i10 = e11.f10124a;
            if (i10 != 429 && i10 != 502 && i10 != 503 && i10 != 504) {
                z10 = false;
            } else {
                z10 = true;
            }
            c cVar4 = this.f10150g;
            if (z10) {
                int i11 = cVar4.a().f10160a + 1;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                int[] iArr = f10143j;
                cVar4.c(i11, new Date(date.getTime() + (timeUnit.toMillis(iArr[Math.min(i11, iArr.length) - 1]) / 2) + this.f10147d.nextInt((int) r7)));
            }
            c.a a10 = cVar4.a();
            int i12 = e11.f10124a;
            if (a10.f10160a > 1 || i12 == 429) {
                z11 = true;
            }
            if (!z11) {
                if (i12 != 401) {
                    if (i12 != 403) {
                        if (i12 != 429) {
                            if (i12 != 500) {
                                switch (i12) {
                                    case 502:
                                    case 503:
                                    case 504:
                                        str3 = "The server is unavailable. Please try again later.";
                                        break;
                                    default:
                                        str3 = "The server returned an unexpected error.";
                                        break;
                                }
                            } else {
                                str3 = "There was an internal server error.";
                            }
                        } else {
                            throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
                        }
                    } else {
                        str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
                    }
                } else {
                    str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
                }
                throw new FirebaseRemoteConfigServerException(e11.f10124a, "Fetch failed: ".concat(str3), e11);
            }
            a10.f10161b.getTime();
            throw new FirebaseRemoteConfigFetchThrottledException();
        }
    }

    public final Task c(long j10, Task task, final Map map) {
        Task continueWithTask;
        boolean before;
        final Date date = new Date(System.currentTimeMillis());
        boolean isSuccessful = task.isSuccessful();
        Date date2 = null;
        c cVar = this.f10150g;
        if (isSuccessful) {
            cVar.getClass();
            Date date3 = new Date(cVar.f10156a.getLong("last_fetch_time_in_millis", -1L));
            if (date3.equals(c.f10154e)) {
                before = false;
            } else {
                before = date.before(new Date(TimeUnit.SECONDS.toMillis(j10) + date3.getTime()));
            }
            if (before) {
                return Tasks.forResult(new a(2, null, null));
            }
        }
        Date date4 = cVar.a().f10161b;
        if (date.before(date4)) {
            date2 = date4;
        }
        Executor executor = this.f10146c;
        if (date2 != null) {
            String format = String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(date2.getTime() - date.getTime())));
            date2.getTime();
            continueWithTask = Tasks.forException(new FirebaseRemoteConfigFetchThrottledException(format));
        } else {
            gg.c cVar2 = this.f10144a;
            final Task<String> id2 = cVar2.getId();
            final Task a10 = cVar2.a();
            continueWithTask = Tasks.whenAllComplete((Task<?>[]) new Task[]{id2, a10}).continueWithTask(executor, new Continuation() { // from class: bh.d
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task2) {
                    Object onSuccessTask;
                    Date date5 = date;
                    Map<String, String> map2 = map;
                    com.google.firebase.remoteconfig.internal.b bVar = com.google.firebase.remoteconfig.internal.b.this;
                    bVar.getClass();
                    Task task3 = id2;
                    if (!task3.isSuccessful()) {
                        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task3.getException()));
                    }
                    Task task4 = a10;
                    if (!task4.isSuccessful()) {
                        return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task4.getException()));
                    }
                    try {
                        b.a b9 = bVar.b((String) task3.getResult(), ((gg.f) task4.getResult()).a(), date5, map2);
                        if (b9.f10151a != 0) {
                            onSuccessTask = Tasks.forResult(b9);
                        } else {
                            onSuccessTask = bVar.f10148e.d(b9.f10152b).onSuccessTask(bVar.f10146c, new a1.c(b9, 15));
                        }
                        return onSuccessTask;
                    } catch (FirebaseRemoteConfigException e10) {
                        return Tasks.forException(e10);
                    }
                }
            });
        }
        return continueWithTask.continueWithTask(executor, new y(6, this, date));
    }

    public final Task<a> d(EnumC0127b enumC0127b, int i10) {
        HashMap hashMap = new HashMap(this.h);
        hashMap.put("X-Firebase-RC-Fetch-Type", enumC0127b.getValue() + "/" + i10);
        return this.f10148e.b().continueWithTask(this.f10146c, new i2.g(11, this, hashMap));
    }

    public final HashMap e() {
        HashMap hashMap = new HashMap();
        je.a aVar = this.f10145b.get();
        if (aVar == null) {
            return hashMap;
        }
        for (Map.Entry<String, Object> entry : aVar.b(false).entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return hashMap;
    }
}
