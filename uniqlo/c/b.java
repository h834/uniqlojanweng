package c;

import aj.t;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.service.notification.StatusBarNotification;
import androidx.browser.trusted.TrustedWebActivityService;
import h0.r;

/* compiled from: ITrustedWebActivityService.java */
/* loaded from: classes.dex */
public abstract class b extends Binder implements IInterface {
    public b() {
        attachInterface(this, "android.support.customtabs.trusted.ITrustedWebActivityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        IInterface queryLocalInterface;
        Bundle bundle;
        Object[] objArr;
        NotificationChannel notificationChannel;
        boolean z10 = false;
        if (i10 != 9) {
            if (i10 != 1598968902) {
                Notification notification = null;
                Bundle bundle2 = null;
                Bundle bundle3 = null;
                switch (i10) {
                    case 2:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        if (parcel.readInt() != 0) {
                            bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        } else {
                            bundle = null;
                        }
                        TrustedWebActivityService.a aVar = (TrustedWebActivityService.a) this;
                        aVar.b();
                        t.K(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
                        t.K(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
                        t.K(bundle, "android.support.customtabs.trusted.NOTIFICATION");
                        t.K(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
                        String string = bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG");
                        int i12 = bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID");
                        Notification notification2 = (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION");
                        String string2 = bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME");
                        TrustedWebActivityService trustedWebActivityService = TrustedWebActivityService.this;
                        trustedWebActivityService.b();
                        if (new r(trustedWebActivityService).a()) {
                            String a10 = TrustedWebActivityService.a(string2);
                            NotificationManager notificationManager = trustedWebActivityService.f2774a;
                            notificationManager.createNotificationChannel(new NotificationChannel(a10, string2, 3));
                            if (notificationManager.getNotificationChannel(a10).getImportance() != 0) {
                                Notification.Builder recoverBuilder = Notification.Builder.recoverBuilder(trustedWebActivityService, notification2);
                                recoverBuilder.setChannelId(a10);
                                notification = recoverBuilder.build();
                            }
                            NotificationChannel notificationChannel2 = trustedWebActivityService.f2774a.getNotificationChannel(a10);
                            if (notificationChannel2 != null && notificationChannel2.getImportance() == 0) {
                                objArr = false;
                            } else {
                                objArr = true;
                            }
                            if (objArr != false) {
                                trustedWebActivityService.f2774a.notify(string, i12, notification);
                                z10 = true;
                            }
                        }
                        Bundle bundle4 = new Bundle();
                        bundle4.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", z10);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        bundle4.writeToParcel(parcel2, 1);
                        return true;
                    case 3:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        if (parcel.readInt() != 0) {
                            bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        TrustedWebActivityService.a aVar2 = (TrustedWebActivityService.a) this;
                        aVar2.b();
                        t.K(bundle3, "android.support.customtabs.trusted.PLATFORM_TAG");
                        t.K(bundle3, "android.support.customtabs.trusted.PLATFORM_ID");
                        String string3 = bundle3.getString("android.support.customtabs.trusted.PLATFORM_TAG");
                        int i13 = bundle3.getInt("android.support.customtabs.trusted.PLATFORM_ID");
                        TrustedWebActivityService trustedWebActivityService2 = TrustedWebActivityService.this;
                        trustedWebActivityService2.b();
                        trustedWebActivityService2.f2774a.cancel(string3, i13);
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        TrustedWebActivityService.a aVar3 = (TrustedWebActivityService.a) this;
                        aVar3.b();
                        int d5 = TrustedWebActivityService.this.d();
                        parcel2.writeNoException();
                        parcel2.writeInt(d5);
                        return true;
                    case 5:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        TrustedWebActivityService.a aVar4 = (TrustedWebActivityService.a) this;
                        aVar4.b();
                        TrustedWebActivityService trustedWebActivityService3 = TrustedWebActivityService.this;
                        trustedWebActivityService3.b();
                        StatusBarNotification[] activeNotifications = trustedWebActivityService3.f2774a.getActiveNotifications();
                        Bundle bundle5 = new Bundle();
                        bundle5.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", activeNotifications);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        bundle5.writeToParcel(parcel2, 1);
                        return true;
                    case 6:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        if (parcel.readInt() != 0) {
                            bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                        }
                        TrustedWebActivityService.a aVar5 = (TrustedWebActivityService.a) this;
                        aVar5.b();
                        t.K(bundle2, "android.support.customtabs.trusted.CHANNEL_NAME");
                        String string4 = bundle2.getString("android.support.customtabs.trusted.CHANNEL_NAME");
                        TrustedWebActivityService trustedWebActivityService4 = TrustedWebActivityService.this;
                        trustedWebActivityService4.b();
                        if (new r(trustedWebActivityService4).a() && ((notificationChannel = trustedWebActivityService4.f2774a.getNotificationChannel(TrustedWebActivityService.a(string4))) == null || notificationChannel.getImportance() != 0)) {
                            z10 = true;
                        }
                        Bundle bundle6 = new Bundle();
                        bundle6.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", z10);
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        bundle6.writeToParcel(parcel2, 1);
                        return true;
                    case 7:
                        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
                        TrustedWebActivityService.a aVar6 = (TrustedWebActivityService.a) this;
                        aVar6.b();
                        TrustedWebActivityService trustedWebActivityService5 = TrustedWebActivityService.this;
                        int d10 = trustedWebActivityService5.d();
                        Bundle bundle7 = new Bundle();
                        if (d10 != -1) {
                            bundle7.putParcelable("android.support.customtabs.trusted.SMALL_ICON_BITMAP", BitmapFactory.decodeResource(trustedWebActivityService5.getResources(), d10));
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(1);
                        bundle7.writeToParcel(parcel2, 1);
                        return true;
                    default:
                        return super.onTransact(i10, parcel, parcel2, i11);
                }
            }
            parcel2.writeString("android.support.customtabs.trusted.ITrustedWebActivityService");
            return true;
        }
        parcel.enforceInterface("android.support.customtabs.trusted.ITrustedWebActivityService");
        parcel.readString();
        if (parcel.readInt() != 0) {
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        TrustedWebActivityService.a aVar7 = (TrustedWebActivityService.a) this;
        aVar7.b();
        if (readStrongBinder != null && (queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.customtabs.trusted.ITrustedWebActivityCallback")) != null && (queryLocalInterface instanceof a)) {
        }
        TrustedWebActivityService.this.getClass();
        parcel2.writeNoException();
        parcel2.writeInt(0);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
