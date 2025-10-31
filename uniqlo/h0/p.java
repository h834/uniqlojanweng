package h0;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import h0.u;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: NotificationCompatBuilder.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15035a;

    /* renamed from: b, reason: collision with root package name */
    public final Notification.Builder f15036b;

    /* renamed from: c, reason: collision with root package name */
    public final m f15037c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f15038d;

    public p(m mVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        Bundle bundle;
        Icon icon;
        Bundle bundle2;
        new ArrayList();
        this.f15038d = new Bundle();
        this.f15037c = mVar;
        this.f15035a = mVar.f15014a;
        Notification.Builder builder = new Notification.Builder(mVar.f15014a, mVar.f15031s);
        this.f15036b = builder;
        Notification notification = mVar.u;
        Bundle[] bundleArr = null;
        Notification.Builder lights = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z10);
        if ((notification.flags & 8) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z11);
        if ((notification.flags & 16) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        onlyAlertOnce.setAutoCancel(z12).setDefaults(notification.defaults).setContentTitle(mVar.f15018e).setContentText(mVar.f15019f).setContentInfo(null).setContentIntent(mVar.f15020g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon(mVar.h).setNumber(mVar.f15021i).setProgress(0, 0, false);
        builder.setSubText(null).setUsesChronometer(false).setPriority(mVar.f15022j);
        Iterator<i> it = mVar.f15015b.iterator();
        while (it.hasNext()) {
            i next = it.next();
            IconCompat a10 = next.a();
            if (a10 != null) {
                icon = IconCompat.a.c(a10, null);
            } else {
                icon = null;
            }
            Notification.Action.Builder builder2 = new Notification.Action.Builder(icon, next.f15007i, next.f15008j);
            w[] wVarArr = next.f15002c;
            if (wVarArr != null) {
                int length = wVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (wVarArr.length <= 0) {
                    for (int i11 = 0; i11 < length; i11++) {
                        builder2.addRemoteInput(remoteInputArr[i11]);
                    }
                } else {
                    w wVar = wVarArr[0];
                    throw null;
                }
            }
            Bundle bundle3 = next.f15000a;
            if (bundle3 != null) {
                bundle2 = new Bundle(bundle3);
            } else {
                bundle2 = new Bundle();
            }
            boolean z13 = next.f15003d;
            bundle2.putBoolean("android.support.allowGeneratedReplies", z13);
            int i12 = Build.VERSION.SDK_INT;
            builder2.setAllowGeneratedReplies(z13);
            int i13 = next.f15005f;
            bundle2.putInt("android.support.action.semanticAction", i13);
            builder2.setSemanticAction(i13);
            if (i12 >= 29) {
                builder2.setContextual(next.f15006g);
            }
            if (i12 >= 31) {
                builder2.setAuthenticationRequired(next.f15009k);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", next.f15004e);
            builder2.addExtras(bundle2);
            this.f15036b.addAction(builder2.build());
        }
        Bundle bundle4 = mVar.f15026n;
        if (bundle4 != null) {
            this.f15038d.putAll(bundle4);
        }
        this.f15036b.setShowWhen(mVar.f15023k);
        this.f15036b.setLocalOnly(mVar.f15025m).setGroup(null).setGroupSummary(false).setSortKey(null);
        this.f15036b.setCategory(null).setColor(mVar.f15027o).setVisibility(mVar.f15028p).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList = mVar.f15033v;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                this.f15036b.addPerson(it2.next());
            }
        }
        ArrayList<i> arrayList2 = mVar.f15017d;
        if (arrayList2.size() > 0) {
            if (mVar.f15026n == null) {
                mVar.f15026n = new Bundle();
            }
            Bundle bundle5 = mVar.f15026n.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i14 = 0;
            while (i14 < arrayList2.size()) {
                String num = Integer.toString(i14);
                i iVar = arrayList2.get(i14);
                Object obj = q.f15039a;
                Bundle bundle8 = new Bundle();
                IconCompat a11 = iVar.a();
                if (a11 != null) {
                    i10 = a11.b();
                } else {
                    i10 = 0;
                }
                bundle8.putInt("icon", i10);
                bundle8.putCharSequence("title", iVar.f15007i);
                bundle8.putParcelable("actionIntent", iVar.f15008j);
                Bundle bundle9 = iVar.f15000a;
                if (bundle9 != null) {
                    bundle = new Bundle(bundle9);
                } else {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android.support.allowGeneratedReplies", iVar.f15003d);
                bundle8.putBundle("extras", bundle);
                w[] wVarArr2 = iVar.f15002c;
                if (wVarArr2 != null) {
                    bundleArr = new Bundle[wVarArr2.length];
                    if (wVarArr2.length > 0) {
                        w wVar2 = wVarArr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", iVar.f15004e);
                bundle8.putInt("semanticAction", iVar.f15005f);
                bundle7.putBundle(num, bundle8);
                i14++;
                bundleArr = null;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (mVar.f15026n == null) {
                mVar.f15026n = new Bundle();
            }
            mVar.f15026n.putBundle("android.car.EXTENSIONS", bundle5);
            this.f15038d.putBundle("android.car.EXTENSIONS", bundle6);
        }
        this.f15036b.setExtras(mVar.f15026n).setRemoteInputHistory(null);
        RemoteViews remoteViews = mVar.f15029q;
        if (remoteViews != null) {
            this.f15036b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = mVar.f15030r;
        if (remoteViews2 != null) {
            this.f15036b.setCustomBigContentView(remoteViews2);
        }
        this.f15036b.setBadgeIconType(0).setSettingsText(null).setShortcutId(null).setTimeoutAfter(0L).setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(mVar.f15031s)) {
            this.f15036b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator<u> it3 = mVar.f15016c.iterator();
        while (it3.hasNext()) {
            u next2 = it3.next();
            Notification.Builder builder3 = this.f15036b;
            next2.getClass();
            builder3.addPerson(u.a.b(next2));
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f15036b.setAllowSystemGeneratedContextualActions(mVar.f15032t);
            this.f15036b.setBubbleMetadata(null);
        }
    }
}
