package td;

import ag.x;
import android.app.PendingIntent;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes2.dex */
public class a extends Binder implements IInterface {
    public a() {
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        Parcelable parcelable;
        if (i10 > 16777215) {
            if (super.onTransact(i10, parcel, parcel2, i11)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        f fVar = (f) this;
        if (i10 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        int i12 = b.f31650a;
        if (parcel.readInt() == 0) {
            parcelable = null;
        } else {
            parcelable = (Parcelable) creator.createFromParcel(parcel);
        }
        Bundle bundle = (Bundle) parcelable;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            sd.g gVar = (sd.g) fVar;
            q qVar = gVar.f30712c.f30714a;
            if (qVar != null) {
                TaskCompletionSource taskCompletionSource = gVar.f30711b;
                synchronized (qVar.f31673f) {
                    qVar.f31672e.remove(taskCompletionSource);
                }
                synchronized (qVar.f31673f) {
                    if (qVar.f31677k.get() > 0 && qVar.f31677k.decrementAndGet() > 0) {
                        qVar.f31669b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                    } else {
                        qVar.a().post(new l(qVar));
                    }
                }
            }
            gVar.f30710a.a("onGetLaunchReviewFlowInfo", new Object[0]);
            gVar.f30711b.trySetResult(new sd.b((PendingIntent) bundle.get("confirmation_intent"), bundle.getBoolean("is_review_no_op")));
            return true;
        }
        throw new BadParcelableException(x.f("Parcel data not fully consumed, unread size: ", dataAvail));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
