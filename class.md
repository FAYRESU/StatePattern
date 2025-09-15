classDiagram
    %% Interface State
    <<interface>> State
    State : +insertQuarter()
    State : +ejectQuarter()
    State : +turnCrank()
    State : +dispense()

    %% Context
    class GumballMachine {
        -state: State
        -count: int
        +GumballMachine(int count)
        +setState(State)
        +getState(): State
        +getCount(): int
        +releaseBall()
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
    }

    %% Concrete States
    class NoQuarterState {
        -gumballMachine: GumballMachine
        +NoQuarterState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }
    class HasQuarterState {
        -gumballMachine: GumballMachine
        +HasQuarterState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }
    class SoldState {
        -gumballMachine: GumballMachine
        +SoldState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }
    class SoldOutState {
        -gumballMachine: GumballMachine
        +SoldOutState(GumballMachine)
        +insertQuarter()
        +ejectQuarter()
        +turnCrank()
        +dispense()
    }

    %% Implement Relationships
    State <|.. NoQuarterState
    State <|.. HasQuarterState
    State <|.. SoldState
    State <|.. SoldOutState

    %% Associations
    GumballMachine o-- "1" State : currentState
    NoQuarterState --> "1" GumballMachine : context
    HasQuarterState --> "1" GumballMachine : context
    SoldState --> "1" GumballMachine : context
    SoldOutState --> "1" GumballMachine : context
