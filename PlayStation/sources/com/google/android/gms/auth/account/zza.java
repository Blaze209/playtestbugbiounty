package com.google.android.gms.auth.account;

import E7.a;
import android.accounts.Account;
import android.os.Parcel;
import com.google.android.gms.internal.auth.n;
import com.google.android.gms.internal.auth.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zza extends zzb implements a {
    public zza() {
        super("com.google.android.gms.auth.account.IWorkAccountCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean Z(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            int i12 = n.f26995b;
            int i13 = parcel.readInt();
            n.b(parcel);
            f2(i13 != 0);
        } else {
            Account account = (Account) n.a(parcel, Account.CREATOR);
            n.b(parcel);
            J3(account);
        }
        return true;
    }
}
