package n4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.jvm.internal.Intrinsics;
import n4.f;

/* compiled from: IMultiInstanceInvalidationService.java */
/* loaded from: classes.dex */
public interface g extends IInterface {
    void S(int i10, String[] strArr);

    int r(f fVar, String str);

    /* compiled from: IMultiInstanceInvalidationService.java */
    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements g {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f23996a = 0;

        /* compiled from: IMultiInstanceInvalidationService.java */
        /* renamed from: n4.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0322a implements g {

            /* renamed from: a, reason: collision with root package name */
            public final IBinder f23997a;

            public C0322a(IBinder iBinder) {
                this.f23997a = iBinder;
            }

            @Override // n4.g
            public final void S(int i10, String[] strArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    obtain.writeInt(i10);
                    obtain.writeStringArray(strArr);
                    this.f23997a.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f23997a;
            }

            @Override // n4.g
            public final int r(f fVar, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                    obtain.writeStrongInterface(fVar);
                    obtain.writeString(str);
                    this.f23997a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            }
            if (i10 != 1598968902) {
                f callback = null;
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            return super.onTransact(i10, parcel, parcel2, i11);
                        }
                        ((MultiInstanceInvalidationService.a) this).S(parcel.readInt(), parcel.createStringArray());
                    } else {
                        IBinder readStrongBinder = parcel.readStrongBinder();
                        if (readStrongBinder != null) {
                            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                            if (queryLocalInterface != null && (queryLocalInterface instanceof f)) {
                                callback = (f) queryLocalInterface;
                            } else {
                                callback = new f.a.C0321a(readStrongBinder);
                            }
                        }
                        int readInt = parcel.readInt();
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                        synchronized (multiInstanceInvalidationService.f5839c) {
                            multiInstanceInvalidationService.f5839c.unregister(callback);
                        }
                        parcel2.writeNoException();
                    }
                } else {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                        if (queryLocalInterface2 != null && (queryLocalInterface2 instanceof f)) {
                            callback = (f) queryLocalInterface2;
                        } else {
                            callback = new f.a.C0321a(readStrongBinder2);
                        }
                    }
                    int r10 = ((MultiInstanceInvalidationService.a) this).r(callback, parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(r10);
                }
                return true;
            }
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
