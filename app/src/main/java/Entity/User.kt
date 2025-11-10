package Entity

import java.time.LocalDate

class User {
    private var userId: Int = 0
    private var name: String=""
    private var fLastName: String=""
    private var sLastName: String=""
    private var email: String=""
    private lateinit var birthday: LocalDate

    constructor()

    constructor( userId: Int, name : String, fLastName: String,
        sLastName: String, email: String, birthday: LocalDate
    )

    {   this.userId=userId
        this.name= name
        this.fLastName=fLastName
        this.sLastName=sLastName
        this.email=email
        this.birthday=birthday

    }

        var ID : Int
        get() = this.userId
            set(value) {this.userId=value}

        var Name: String
            get() = this.name
            set(value) {this.name=value}

        var FLastName: String
        get() = this.fLastName
        set(value) {this.fLastName=value}

        var SLastName: String
        get() = this.sLastName
        set(value) {this.sLastName=value}

        var Email: String
        get() = this.email
        set(value) {this.email=value}

        var Birthday: LocalDate
        get() = this.birthday
        set(value) {this.birthday=value}


}