package b;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.browser.customtabs.CustomTabsService;
import b.a;

/* compiled from: ICustomTabsService.java */
/* loaded from: classes.dex */
public abstract class b extends Binder implements IInterface {
    public b() {
        attachInterface(this, "android.support.customtabs.ICustomTabsService");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1598968902) {
            Bundle bundle = null;
            switch (i10) {
                case 2:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    parcel.readLong();
                    boolean i12 = CustomTabsService.this.i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i12 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean Z = ((CustomTabsService.a) this).Z(a.AbstractBinderC0067a.b(parcel.readStrongBinder()), null);
                    parcel2.writeNoException();
                    parcel2.writeInt(Z ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b9 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    parcel.createTypedArrayList(Bundle.CREATOR);
                    CustomTabsService.a aVar = (CustomTabsService.a) this;
                    PendingIntent H = CustomTabsService.a.H(bundle);
                    if (b9 == null && H == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean b10 = CustomTabsService.this.b();
                    parcel2.writeNoException();
                    parcel2.writeInt(b10 ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                    }
                    Bundle a10 = CustomTabsService.this.a();
                    parcel2.writeNoException();
                    if (a10 != null) {
                        parcel2.writeInt(1);
                        a10.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b11 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    CustomTabsService.a aVar2 = (CustomTabsService.a) this;
                    PendingIntent H2 = CustomTabsService.a.H(bundle);
                    if (b11 == null && H2 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean g4 = CustomTabsService.this.g();
                    parcel2.writeNoException();
                    parcel2.writeInt(g4 ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b12 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    CustomTabsService.a aVar3 = (CustomTabsService.a) this;
                    if (b12 != null) {
                        boolean f10 = CustomTabsService.this.f();
                        parcel2.writeNoException();
                        parcel2.writeInt(f10 ? 1 : 0);
                        return true;
                    }
                    throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                case 8:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b13 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    CustomTabsService.a aVar4 = (CustomTabsService.a) this;
                    PendingIntent H3 = CustomTabsService.a.H(bundle);
                    if (b13 == null && H3 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    int d5 = CustomTabsService.this.d();
                    parcel2.writeNoException();
                    parcel2.writeInt(d5);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b14 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    parcel.readInt();
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    CustomTabsService.a aVar5 = (CustomTabsService.a) this;
                    PendingIntent H4 = CustomTabsService.a.H(bundle);
                    if (b14 == null && H4 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean h = CustomTabsService.this.h();
                    parcel2.writeNoException();
                    parcel2.writeInt(h ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b15 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    boolean Z2 = ((CustomTabsService.a) this).Z(b15, CustomTabsService.a.H(bundle));
                    parcel2.writeNoException();
                    parcel2.writeInt(Z2 ? 1 : 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b16 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    CustomTabsService.a aVar6 = (CustomTabsService.a) this;
                    PendingIntent H5 = CustomTabsService.a.H(bundle);
                    if (b16 == null && H5 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean f11 = CustomTabsService.this.f();
                    parcel2.writeNoException();
                    parcel2.writeInt(f11 ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a b17 = a.AbstractBinderC0067a.b(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    parcel.readInt();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    CustomTabsService.a aVar7 = (CustomTabsService.a) this;
                    PendingIntent H6 = CustomTabsService.a.H(bundle);
                    if (b17 == null && H6 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean e10 = CustomTabsService.this.e();
                    parcel2.writeNoException();
                    parcel2.writeInt(e10 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }
        parcel2.writeString("android.support.customtabs.ICustomTabsService");
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
