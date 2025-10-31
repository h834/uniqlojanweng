package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import lg.a;

/* compiled from: MessagingAnalytics.java */
/* loaded from: classes2.dex */
public final class p {
    public static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            fe.f.d();
            fe.f d5 = fe.f.d();
            d5.a();
            Context context = d5.f13782a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0180 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Intent intent) {
        boolean z10;
        int parseInt;
        int i10;
        String string;
        a.b bVar;
        String string2;
        char c10;
        String string3;
        String str;
        String string4;
        String str2;
        String str3;
        String string5;
        String str4;
        String string6;
        String str5;
        String string7;
        String str6;
        long parseLong;
        long j10;
        lg.a aVar;
        String str7;
        String str8;
        String str9;
        if (d(intent)) {
            c(intent.getExtras(), "_nr");
        }
        int i11 = 0;
        if (intent != null && !FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction())) {
            z10 = a();
        } else {
            z10 = false;
        }
        if (z10) {
            a.EnumC0291a enumC0291a = a.EnumC0291a.MESSAGE_DELIVERED;
            ba.i iVar = FirebaseMessaging.f9929m.get();
            if (iVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            if (intent == null) {
                str7 = "FirebaseMessaging";
                aVar = null;
            } else {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                int i12 = lg.a.f22427p;
                a.b bVar2 = a.b.UNKNOWN;
                a.c cVar = a.c.UNKNOWN_OS;
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    parseInt = ((Integer) obj).intValue();
                } else {
                    if (obj instanceof String) {
                        try {
                            parseInt = Integer.parseInt((String) obj);
                        } catch (NumberFormatException unused) {
                            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
                        }
                    }
                    i10 = 0;
                    string = extras.getString("google.to");
                    if (TextUtils.isEmpty(string)) {
                        try {
                            fe.f d5 = fe.f.d();
                            Object obj2 = com.google.firebase.installations.a.f9908m;
                            string = (String) Tasks.await(((com.google.firebase.installations.a) d5.b(gg.c.class)).getId());
                        } catch (InterruptedException | ExecutionException e10) {
                            throw new RuntimeException(e10);
                        }
                    }
                    String str10 = string;
                    fe.f d10 = fe.f.d();
                    d10.a();
                    String packageName = d10.f13782a.getPackageName();
                    a.c cVar2 = a.c.ANDROID;
                    if (!r.f(extras)) {
                        bVar = a.b.DISPLAY_NOTIFICATION;
                    } else {
                        bVar = a.b.DATA_MESSAGE;
                    }
                    a.b bVar3 = bVar;
                    string2 = extras.getString("google.delivered_priority");
                    if (string2 == null) {
                        if (!"1".equals(extras.getString("google.priority_reduced"))) {
                            string2 = extras.getString("google.priority");
                        }
                        c10 = 2;
                        if (c10 == 2) {
                            i11 = 5;
                        } else if (c10 == 1) {
                            i11 = 10;
                        }
                        int i13 = i11;
                        string3 = extras.getString("google.message_id");
                        if (string3 == null) {
                            string3 = extras.getString("message_id");
                        }
                        if (string3 == null) {
                            str = "";
                        } else {
                            str = string3;
                        }
                        string4 = extras.getString("from");
                        if (string4 == null && string4.startsWith("/topics/")) {
                            str2 = string4;
                        } else {
                            str2 = null;
                        }
                        if (str2 == null) {
                            str3 = "";
                        } else {
                            str3 = str2;
                        }
                        string5 = extras.getString("collapse_key");
                        if (string5 == null) {
                            str4 = "";
                        } else {
                            str4 = string5;
                        }
                        string6 = extras.getString("google.c.a.m_l");
                        if (string6 == null) {
                            str5 = "";
                        } else {
                            str5 = string6;
                        }
                        string7 = extras.getString("google.c.a.c_l");
                        if (string7 == null) {
                            str6 = "";
                        } else {
                            str6 = string7;
                        }
                        if (extras.containsKey("google.c.sender.id")) {
                            try {
                                parseLong = Long.parseLong(extras.getString("google.c.sender.id"));
                            } catch (NumberFormatException e11) {
                                Log.w("FirebaseMessaging", "error parsing project number", e11);
                            }
                            if (parseLong > 0) {
                                j10 = parseLong;
                            } else {
                                j10 = 0;
                            }
                            str7 = "FirebaseMessaging";
                            aVar = new lg.a(j10, str, str10, bVar3, cVar2, packageName, str4, i13, i10, str3, enumC0291a, str5, str6);
                        }
                        fe.f d11 = fe.f.d();
                        d11.a();
                        fe.h hVar = d11.f13784c;
                        str8 = hVar.f13798e;
                        if (str8 != null) {
                            try {
                                parseLong = Long.parseLong(str8);
                            } catch (NumberFormatException e12) {
                                Log.w("FirebaseMessaging", "error parsing sender ID", e12);
                            }
                            if (parseLong > 0) {
                            }
                            str7 = "FirebaseMessaging";
                            aVar = new lg.a(j10, str, str10, bVar3, cVar2, packageName, str4, i13, i10, str3, enumC0291a, str5, str6);
                        }
                        d11.a();
                        str9 = hVar.f13795b;
                        if (!str9.startsWith("1:")) {
                            try {
                                parseLong = Long.parseLong(str9);
                            } catch (NumberFormatException e13) {
                                Log.w("FirebaseMessaging", "error parsing app ID", e13);
                            }
                        } else {
                            String[] split = str9.split(":");
                            if (split.length >= 2) {
                                String str11 = split[1];
                                if (!str11.isEmpty()) {
                                    try {
                                        parseLong = Long.parseLong(str11);
                                    } catch (NumberFormatException e14) {
                                        Log.w("FirebaseMessaging", "error parsing app ID", e14);
                                    }
                                }
                            }
                            parseLong = 0;
                        }
                        if (parseLong > 0) {
                        }
                        str7 = "FirebaseMessaging";
                        aVar = new lg.a(j10, str, str10, bVar3, cVar2, packageName, str4, i13, i10, str3, enumC0291a, str5, str6);
                    }
                    if (!"high".equals(string2)) {
                        c10 = 1;
                    } else {
                        if (!"normal".equals(string2)) {
                            c10 = 0;
                        }
                        c10 = 2;
                    }
                    if (c10 == 2) {
                    }
                    int i132 = i11;
                    string3 = extras.getString("google.message_id");
                    if (string3 == null) {
                    }
                    if (string3 == null) {
                    }
                    string4 = extras.getString("from");
                    if (string4 == null) {
                    }
                    str2 = null;
                    if (str2 == null) {
                    }
                    string5 = extras.getString("collapse_key");
                    if (string5 == null) {
                    }
                    string6 = extras.getString("google.c.a.m_l");
                    if (string6 == null) {
                    }
                    string7 = extras.getString("google.c.a.c_l");
                    if (string7 == null) {
                    }
                    if (extras.containsKey("google.c.sender.id")) {
                    }
                    fe.f d112 = fe.f.d();
                    d112.a();
                    fe.h hVar2 = d112.f13784c;
                    str8 = hVar2.f13798e;
                    if (str8 != null) {
                    }
                    d112.a();
                    str9 = hVar2.f13795b;
                    if (!str9.startsWith("1:")) {
                    }
                    if (parseLong > 0) {
                    }
                    str7 = "FirebaseMessaging";
                    aVar = new lg.a(j10, str, str10, bVar3, cVar2, packageName, str4, i132, i10, str3, enumC0291a, str5, str6);
                }
                i10 = parseInt;
                string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                }
                String str102 = string;
                fe.f d102 = fe.f.d();
                d102.a();
                String packageName2 = d102.f13782a.getPackageName();
                a.c cVar22 = a.c.ANDROID;
                if (!r.f(extras)) {
                }
                a.b bVar32 = bVar;
                string2 = extras.getString("google.delivered_priority");
                if (string2 == null) {
                }
                if (!"high".equals(string2)) {
                }
                if (c10 == 2) {
                }
                int i1322 = i11;
                string3 = extras.getString("google.message_id");
                if (string3 == null) {
                }
                if (string3 == null) {
                }
                string4 = extras.getString("from");
                if (string4 == null) {
                }
                str2 = null;
                if (str2 == null) {
                }
                string5 = extras.getString("collapse_key");
                if (string5 == null) {
                }
                string6 = extras.getString("google.c.a.m_l");
                if (string6 == null) {
                }
                string7 = extras.getString("google.c.a.c_l");
                if (string7 == null) {
                }
                if (extras.containsKey("google.c.sender.id")) {
                }
                fe.f d1122 = fe.f.d();
                d1122.a();
                fe.h hVar22 = d1122.f13784c;
                str8 = hVar22.f13798e;
                if (str8 != null) {
                }
                d1122.a();
                str9 = hVar22.f13795b;
                if (!str9.startsWith("1:")) {
                }
                if (parseLong > 0) {
                }
                str7 = "FirebaseMessaging";
                aVar = new lg.a(j10, str, str102, bVar32, cVar22, packageName2, str4, i1322, i10, str3, enumC0291a, str5, str6);
            }
            if (aVar != null) {
                try {
                    ba.b bVar4 = new ba.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                    ea.u a10 = iVar.a("FCM_CLIENT_EVENT_LOGGING", new ba.c("proto"), new a2.k(20));
                    ba.a aVar2 = new ba.a(new lg.b(aVar), ba.e.DEFAULT, bVar4);
                    a10.getClass();
                    a10.a(aVar2, new a2.d(11));
                } catch (RuntimeException e15) {
                    Log.w(str7, "Failed to send big query analytics payload.", e15);
                }
            }
        }
    }

    public static void c(Bundle bundle, String str) {
        String str2;
        try {
            fe.f.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            String str3 = null;
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            if (bundle.containsKey("google.c.a.udt")) {
                str3 = bundle.getString("google.c.a.udt");
            }
            if (str3 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(str3));
                } catch (NumberFormatException e11) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            if (r.f(bundle)) {
                str2 = "display";
            } else {
                str2 = "data";
            }
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            je.a aVar = (je.a) fe.f.d().b(je.a.class);
            if (aVar != null) {
                aVar.c("fcm", str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static boolean d(Intent intent) {
        Bundle extras;
        if (intent == null || FirebaseMessagingService.ACTION_DIRECT_BOOT_REMOTE_INTENT.equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }
}
